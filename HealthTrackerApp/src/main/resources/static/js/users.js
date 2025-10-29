const API_BASE_URL = 'http://localhost:8080/api';

// Load users on page load
document.addEventListener('DOMContentLoaded', function() {
    loadUsers();
    setupFormSubmit();
});

// Load all users
async function loadUsers() {
    try {
        const response = await fetch(`${API_BASE_URL}/users`);
        const users = await response.json();
        
        const tableBody = document.getElementById('usersTable');
        
        if (users.length === 0) {
            tableBody.innerHTML = '<tr><td colspan="6" class="loading">No users found</td></tr>';
            return;
        }

        tableBody.innerHTML = users.map(user => `
            <tr>
                <td>${user.userId}</td>
                <td>${user.name}</td>
                <td>${user.email}</td>
                <td>${user.contactNo || 'N/A'}</td>
                <td>${formatDateTime(user.joinDate)}</td>
                <td>
                    <button class="btn btn-danger btn-sm" onclick="deleteUser(${user.userId})">Delete</button>
                </td>
            </tr>
        `).join('');
    } catch (error) {
        console.error('Error loading users:', error);
        document.getElementById('usersTable').innerHTML = 
            '<tr><td colspan="6" class="loading">Error loading users</td></tr>';
    }
}

// Show add user form
function showAddUserForm() {
    document.getElementById('addUserForm').style.display = 'block';
    document.getElementById('userForm').reset();
}

// Hide add user form
function hideAddUserForm() {
    document.getElementById('addUserForm').style.display = 'none';
    document.getElementById('userForm').reset();
}

// Setup form submit
function setupFormSubmit() {
    document.getElementById('userForm').addEventListener('submit', async function(e) {
        e.preventDefault();
        
        const formData = {
            name: document.getElementById('userName').value,
            email: document.getElementById('userEmail').value,
            contactNo: document.getElementById('userContact').value
        };

        try {
            const response = await fetch(`${API_BASE_URL}/users`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify(formData)
            });

            if (response.ok) {
                alert('User added successfully!');
                hideAddUserForm();
                loadUsers();
            } else {
                alert('Error adding user. Please try again.');
            }
        } catch (error) {
            console.error('Error adding user:', error);
            alert('Error adding user. Please try again.');
        }
    });
}

// Delete user
async function deleteUser(userId) {
    if (!confirm('Are you sure you want to delete this user? This will also delete all associated checkups and test results.')) {
        return;
    }

    try {
        const response = await fetch(`${API_BASE_URL}/users/${userId}`, {
            method: 'DELETE'
        });

        if (response.ok) {
            alert('User deleted successfully!');
            loadUsers();
        } else {
            alert('Error deleting user. Please try again.');
        }
    } catch (error) {
        console.error('Error deleting user:', error);
        alert('Error deleting user. Please try again.');
    }
}

// Format date time
function formatDateTime(dateTimeString) {
    if (!dateTimeString) return 'N/A';
    const date = new Date(dateTimeString);
    return date.toLocaleDateString() + ' ' + date.toLocaleTimeString();
}

