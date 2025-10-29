const API_BASE_URL = 'http://localhost:8080/api';

// Load users on page load
document.addEventListener('DOMContentLoaded', function() {
    loadUsers();
});

// Load users for dropdown
async function loadUsers() {
    try {
        const response = await fetch(`${API_BASE_URL}/users`);
        const users = await response.json();
        
        const userSelect = document.getElementById('reportUserId');
        userSelect.innerHTML = '<option value="">-- Select User --</option>';
        
        users.forEach(user => {
            userSelect.innerHTML += `<option value="${user.userId}">${user.name} (${user.email})</option>`;
        });
    } catch (error) {
        console.error('Error loading users:', error);
    }
}

// Generate report
async function generateReport() {
    const userId = document.getElementById('reportUserId').value;

    if (!userId) {
        document.getElementById('reportContainer').style.display = 'none';
        document.getElementById('reportHistorySection').style.display = 'none';
        return;
    }

    try {
        const response = await fetch(`${API_BASE_URL}/reports/user/${userId}`);
        const report = await response.json();

        displayReport(report);

        // Load report history after generating
        loadReportHistory(userId);
    } catch (error) {
        console.error('Error generating report:', error);
        alert('Error generating report. Please try again.');
    }
}

// Load report history
async function loadReportHistory(userId) {
    try {
        const response = await fetch(`${API_BASE_URL}/reports/history/user/${userId}`);
        const reports = await response.json();

        const historySection = document.getElementById('reportHistorySection');
        const tableBody = document.getElementById('reportHistoryTable');

        if (reports && reports.length > 0) {
            historySection.style.display = 'block';
            tableBody.innerHTML = reports.map(report => `
                <tr>
                    <td>${report.reportId}</td>
                    <td>${formatDateTime(report.generatedDate)}</td>
                    <td>${report.totalCheckups}</td>
                    <td>${report.totalTests}</td>
                    <td>${report.lastCheckupDate}</td>
                    <td>${report.alerts || 'None'}</td>
                </tr>
            `).join('');
        } else {
            historySection.style.display = 'block';
            tableBody.innerHTML = '<tr><td colspan="6">No report history available</td></tr>';
        }
    } catch (error) {
        console.error('Error loading report history:', error);
    }
}

// Display report
function displayReport(report) {
    document.getElementById('reportContainer').style.display = 'block';
    
    // User Information
    document.getElementById('reportUserName').textContent = report.user.name;
    document.getElementById('reportUserEmail').textContent = report.user.email;
    document.getElementById('reportUserContact').textContent = report.user.contactNo || 'N/A';
    document.getElementById('reportUserJoinDate').textContent = formatDateTime(report.user.joinDate);
    
    // Summary Stats
    document.getElementById('reportTotalCheckups').textContent = report.totalCheckups;
    
    if (report.recentCheckups && report.recentCheckups.length > 0) {
        const lastCheckupDate = report.recentCheckups[0].checkupDate;
        document.getElementById('reportLastCheckup').textContent = lastCheckupDate;
    } else {
        document.getElementById('reportLastCheckup').textContent = 'N/A';
    }
    
    // Alerts
    const alertsContainer = document.getElementById('reportAlerts');
    if (report.alerts && report.alerts.length > 0) {
        alertsContainer.innerHTML = report.alerts.map(alert => 
            `<div class="alert">${alert}</div>`
        ).join('');
    } else {
        alertsContainer.innerHTML = '<p class="alert success">No alerts! Health checkups are up to date.</p>';
    }
    
    // Recent Checkups
    const checkupsTable = document.getElementById('reportCheckupsTable');
    if (report.recentCheckups && report.recentCheckups.length > 0) {
        checkupsTable.innerHTML = report.recentCheckups.map(checkup => `
            <tr>
                <td>${checkup.checkupDate}</td>
                <td>${checkup.doctorName || 'N/A'}</td>
                <td>${checkup.clinicName || 'N/A'}</td>
                <td>${checkup.notes || 'N/A'}</td>
                <td>${checkup.testResults ? checkup.testResults.length : 0} tests</td>
            </tr>
        `).join('');
    } else {
        checkupsTable.innerHTML = '<tr><td colspan="5">No checkups found</td></tr>';
    }
    
    // Test Trends
    const trendsContainer = document.getElementById('testTrendsContainer');
    if (report.testTrends && Object.keys(report.testTrends).length > 0) {
        let trendsHTML = '';
        
        for (const [testName, results] of Object.entries(report.testTrends)) {
            trendsHTML += `
                <div class="section" style="background: #f8f9fa; padding: 1rem; margin-bottom: 1rem; border-radius: 5px;">
                    <h4 style="color: #667eea; margin-bottom: 1rem;">${testName}</h4>
                    <table class="data-table">
                        <thead>
                            <tr>
                                <th>Result Value</th>
                                <th>Normal Range</th>
                                <th>Remarks</th>
                            </tr>
                        </thead>
                        <tbody>
                            ${results.map(result => `
                                <tr>
                                    <td>${result.resultValue}</td>
                                    <td>${result.normalRange || 'N/A'}</td>
                                    <td>${result.remarks || 'N/A'}</td>
                                </tr>
                            `).join('')}
                        </tbody>
                    </table>
                </div>
            `;
        }
        
        trendsContainer.innerHTML = trendsHTML;
    } else {
        trendsContainer.innerHTML = '<p>No test trends available</p>';
    }
}

// Format date time
function formatDateTime(dateTimeString) {
    if (!dateTimeString) return 'N/A';
    const date = new Date(dateTimeString);
    return date.toLocaleDateString() + ' ' + date.toLocaleTimeString();
}

