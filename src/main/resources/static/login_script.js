const API_URL = "http://localhost:8080/users/access"; // Adjust if deployed

document.getElementById('loginForm').addEventListener('submit', async (e) => {
    e.preventDefault();
    const username = document.getElementById('usernameInput').value;

    try {
        // 1. Call the backend to get the User ID
        const response = await fetch(API_URL, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ username: username })
        });

        if (response.ok) {
            const user = await response.json();

            // 2. Store the User ID and Name in LocalStorage (The "Session")
            localStorage.setItem('userId', user.id);
            localStorage.setItem('username', user.username);

            // 3. Redirect to the Dashboard
            window.location.href = 'inventory-manager.html';
        } else {
            alert("Login failed!");
        }
    } catch (error) {
        console.error("Error:", error);
        alert("Server error. Is Spring Boot running?");
    }
});