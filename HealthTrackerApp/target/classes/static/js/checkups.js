const API_BASE_URL = 'http://localhost:8080/api';
let allCheckups = [];

// Load data on page load
document.addEventListener('DOMContentLoaded', function() {
    loadUsers();
    loadCheckups();
    setupCheckupFormSubmit();
    setupTestFormSubmit();
    setMaxDate();
});

// Set max date to today
function setMaxDate() {
    const today = new Date().toISOString().split('T')[0];
    document.getElementById('checkupDate').setAttribute('max', today);
}

// Load users for dropdown
async function loadUsers() {
    try {
        const response = await fetch(`${API_BASE_URL}/users`);
        const users = await response.json();
        
        const checkupUserSelect = document.getElementById('checkupUserId');
        const filterUserSelect = document.getElementById('filterUser');
        
        checkupUserSelect.innerHTML = '<option value="">-- Select User --</option>';
        filterUserSelect.innerHTML = '<option value="">All Users</option>';
        
        users.forEach(user => {
            checkupUserSelect.innerHTML += `<option value="${user.userId}">${user.name} (${user.email})</option>`;
            filterUserSelect.innerHTML += `<option value="${user.userId}">${user.name}</option>`;
        });
    } catch (error) {
        console.error('Error loading users:', error);
    }
}

// Load all checkups
async function loadCheckups() {
    try {
        const response = await fetch(`${API_BASE_URL}/checkups`);
        allCheckups = await response.json();
        displayCheckups(allCheckups);
    } catch (error) {
        console.error('Error loading checkups:', error);
        document.getElementById('checkupsTable').innerHTML = 
            '<tr><td colspan="7" class="loading">Error loading checkups</td></tr>';
    }
}

// Display checkups
function displayCheckups(checkups) {
    const tableBody = document.getElementById('checkupsTable');
    
    if (checkups.length === 0) {
        tableBody.innerHTML = '<tr><td colspan="7" class="loading">No checkups found</td></tr>';
        return;
    }

    tableBody.innerHTML = checkups.map(checkup => `
        <tr>
            <td>${checkup.checkupId}</td>
            <td>${checkup.userId}</td>
            <td>${checkup.checkupDate}</td>
            <td>${checkup.doctorName || 'N/A'}</td>
            <td>${checkup.clinicName || 'N/A'}</td>
            <td>${checkup.notes || 'N/A'}</td>
            <td>
                <button class="btn btn-info btn-sm" onclick="viewTestResults(${checkup.checkupId})">View Tests</button>
                <button class="btn btn-danger btn-sm" onclick="deleteCheckup(${checkup.checkupId})">Delete</button>
            </td>
        </tr>
    `).join('');
}

// Filter checkups by user
function filterCheckups() {
    const userId = document.getElementById('filterUser').value;
    
    if (userId === '') {
        displayCheckups(allCheckups);
    } else {
        const filtered = allCheckups.filter(c => c.userId == userId);
        displayCheckups(filtered);
    }
}

// Show add checkup form
function showAddCheckupForm() {
    document.getElementById('addCheckupForm').style.display = 'block';
    document.getElementById('checkupForm').reset();
}

// Hide add checkup form
function hideAddCheckupForm() {
    document.getElementById('addCheckupForm').style.display = 'none';
    document.getElementById('checkupForm').reset();
}

// Setup checkup form submit
function setupCheckupFormSubmit() {
    document.getElementById('checkupForm').addEventListener('submit', async function(e) {
        e.preventDefault();
        
        const formData = {
            userId: parseInt(document.getElementById('checkupUserId').value),
            checkupDate: document.getElementById('checkupDate').value,
            doctorName: document.getElementById('doctorName').value,
            clinicName: document.getElementById('clinicName').value,
            notes: document.getElementById('notes').value
        };

        try {
            const response = await fetch(`${API_BASE_URL}/checkups`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify(formData)
            });

            if (response.ok) {
                alert('Checkup added successfully!');
                hideAddCheckupForm();
                loadCheckups();
            } else {
                alert('Error adding checkup. Please try again.');
            }
        } catch (error) {
            console.error('Error adding checkup:', error);
            alert('Error adding checkup. Please try again.');
        }
    });
}

// Delete checkup
async function deleteCheckup(checkupId) {
    if (!confirm('Are you sure you want to delete this checkup? This will also delete all associated test results.')) {
        return;
    }

    try {
        const response = await fetch(`${API_BASE_URL}/checkups/${checkupId}`, {
            method: 'DELETE'
        });

        if (response.ok) {
            alert('Checkup deleted successfully!');
            loadCheckups();
            document.getElementById('testResultsSection').style.display = 'none';
        } else {
            alert('Error deleting checkup. Please try again.');
        }
    } catch (error) {
        console.error('Error deleting checkup:', error);
        alert('Error deleting checkup. Please try again.');
    }
}

// View test results
async function viewTestResults(checkupId) {
    document.getElementById('currentCheckupId').textContent = checkupId;
    document.getElementById('testCheckupId').value = checkupId;
    document.getElementById('testResultsSection').style.display = 'block';
    
    try {
        const response = await fetch(`${API_BASE_URL}/testresults/checkup/${checkupId}`);
        const testResults = await response.json();
        
        const tableBody = document.getElementById('testResultsTable');
        
        if (testResults.length === 0) {
            tableBody.innerHTML = '<tr><td colspan="6">No test results found</td></tr>';
            return;
        }

        tableBody.innerHTML = testResults.map(test => `
            <tr>
                <td>${test.testId}</td>
                <td>${test.testName}</td>
                <td>${test.resultValue}</td>
                <td>${test.normalRange || 'N/A'}</td>
                <td>${test.remarks || 'N/A'}</td>
                <td>
                    <button class="btn btn-danger btn-sm" onclick="deleteTestResult(${test.testId}, ${checkupId})">Delete</button>
                </td>
            </tr>
        `).join('');
    } catch (error) {
        console.error('Error loading test results:', error);
    }
}

// Show add test form
function showAddTestForm() {
    document.getElementById('addTestForm').style.display = 'block';
    document.getElementById('testResultForm').reset();
    document.getElementById('testCheckupId').value = document.getElementById('currentCheckupId').textContent;
}

// Hide add test form
function hideAddTestForm() {
    document.getElementById('addTestForm').style.display = 'none';
    document.getElementById('testResultForm').reset();
}

// Setup test form submit
function setupTestFormSubmit() {
    document.getElementById('testResultForm').addEventListener('submit', async function(e) {
        e.preventDefault();
        
        const formData = {
            checkupId: parseInt(document.getElementById('testCheckupId').value),
            testName: document.getElementById('testName').value,
            resultValue: document.getElementById('resultValue').value,
            normalRange: document.getElementById('normalRange').value,
            remarks: document.getElementById('remarks').value
        };

        try {
            const response = await fetch(`${API_BASE_URL}/testresults`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify(formData)
            });

            if (response.ok) {
                alert('Test result added successfully!');
                hideAddTestForm();
                viewTestResults(formData.checkupId);
            } else {
                alert('Error adding test result. Please try again.');
            }
        } catch (error) {
            console.error('Error adding test result:', error);
            alert('Error adding test result. Please try again.');
        }
    });
}

// Delete test result
async function deleteTestResult(testId, checkupId) {
    if (!confirm('Are you sure you want to delete this test result?')) {
        return;
    }

    try {
        const response = await fetch(`${API_BASE_URL}/testresults/${testId}`, {
            method: 'DELETE'
        });

        if (response.ok) {
            alert('Test result deleted successfully!');
            viewTestResults(checkupId);
        } else {
            alert('Error deleting test result. Please try again.');
        }
    } catch (error) {
        console.error('Error deleting test result:', error);
        alert('Error deleting test result. Please try again.');
    }
}

