const API_BASE_URL = 'http://localhost:8080/api';

// Load dashboard data on page load
document.addEventListener('DOMContentLoaded', function() {
    loadDashboardStats();
    loadAlerts();
    loadRecentUsers();
});

// Load dashboard statistics
async function loadDashboardStats() {
    try {
        // Get total users
        const usersResponse = await fetch(`${API_BASE_URL}/users`);
        const users = await usersResponse.json();
        document.getElementById('totalUsers').textContent = users.length;

        // Get total checkups
        const checkupsResponse = await fetch(`${API_BASE_URL}/checkups`);
        const checkups = await checkupsResponse.json();
        document.getElementById('totalCheckups').textContent = checkups.length;

        // Count total tests
        let totalTests = 0;
        for (const checkup of checkups) {
            const testsResponse = await fetch(`${API_BASE_URL}/testresults/checkup/${checkup.checkupId}`);
            const tests = await testsResponse.json();
            totalTests += tests.length;
        }
        document.getElementById('totalTests').textContent = totalTests;

    } catch (error) {
        console.error('Error loading dashboard stats:', error);
    }
}

// Load alerts
async function loadAlerts() {
    try {
        const response = await fetch(`${API_BASE_URL}/reports/alerts`);
        const alerts = await response.json();
        
        const alertsContainer = document.getElementById('alertsContainer');
        document.getElementById('totalAlerts').textContent = alerts.length;

        if (alerts.length === 0) {
            alertsContainer.innerHTML = '<p class="alert info">No alerts at this time. All users are up to date!</p>';
        } else {
            alertsContainer.innerHTML = alerts.map(alert => 
                `<div class="alert">${alert}</div>`
            ).join('');
        }
    } catch (error) {
        console.error('Error loading alerts:', error);
        document.getElementById('alertsContainer').innerHTML = 
            '<p class="alert">Error loading alerts</p>';
    }
}

// Load recent users
async function loadRecentUsers() {
    try {
        const response = await fetch(`${API_BASE_URL}/users`);
        const users = await response.json();
        
        const tableBody = document.getElementById('recentUsersTable');
        
        if (users.length === 0) {
            tableBody.innerHTML = '<tr><td colspan="5" class="loading">No users found</td></tr>';
            return;
        }

        // Show only the 5 most recent users
        const recentUsers = users.slice(-5).reverse();
        
        tableBody.innerHTML = recentUsers.map(user => `
            <tr>
                <td>${user.userId}</td>
                <td>${user.name}</td>
                <td>${user.email}</td>
                <td>${user.contactNo || 'N/A'}</td>
                <td>${formatDateTime(user.joinDate)}</td>
            </tr>
        `).join('');
    } catch (error) {
        console.error('Error loading recent users:', error);
        document.getElementById('recentUsersTable').innerHTML = 
            '<tr><td colspan="5" class="loading">Error loading users</td></tr>';
    }
}

// Format date time
function formatDateTime(dateTimeString) {
    if (!dateTimeString) return 'N/A';
    const date = new Date(dateTimeString);
    return date.toLocaleDateString() + ' ' + date.toLocaleTimeString();
}

