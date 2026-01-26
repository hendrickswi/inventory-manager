const API_URL = "http://localhost:8080/items";
let inventoryData = [];
const userId = localStorage.getItem('userId');
if(!userId){
    window.location.href = 'login.html';
}

// Load initial items when page loads
document.addEventListener("DOMContentLoaded", fetchItems);

// Fetch from Java backend
async function fetchItems() {
    const response = await fetch(API_URL, {
        method: 'GET',
        headers: {
            'Content-Type': 'application/json',
            'X-User-ID' : userId
        }
    });

    inventoryData = await response.json();

    const tableBody = document.getElementById("inventoryTable");
    tableBody.innerHTML = "";

    inventoryData.forEach(item => {
        const row = `
            <tr>
                <td>${item.id}</td>
                <td>${item.name}</td>
                <td>${item.quantity}</td>
                <td>$${item.price.toFixed(2)}</td>
                <td>
                    <button class="btn btn-danger btn-sm" onclick="deleteItem(${item.id})">Delete</button>
                    <button class="btn btn-info btn-sm" onclick="openEditModal(${item.id})">Edit</button>
                </td>
            </tr>
        `;
        tableBody.innerHTML += row;
    });
}

// Show the pop-up window for editing an item and prefill fields
function openEditModal(id) {
    // Find the item in our global array
    const item = inventoryData.find(i => i.id === id);
    if (!item) return;

    // Populate the modal fields
    document.getElementById("editId").value = item.id;
    document.getElementById("editName").value = item.name;
    document.getElementById("editQuantity").value = item.quantity;
    document.getElementById("editPrice").value = item.price;

    // Show the Bootstrap Modal using JS
    const modal = new bootstrap.Modal(document.getElementById('editItemModal'));
    modal.show();
}

// Helper for increment/decrement/custom quantity change buttons
function adjustQuantity(amount) {
    const input = document.getElementById("editQuantity");
    let currentVal = parseInt(input.value) || 0;

    let newVal = currentVal + amount;
    if(newVal < 0) newVal = 0;
    input.value = newVal;
}

// Handle adding items to inventory
document.getElementById("addItemForm").addEventListener("submit", async (e) => {
    e.preventDefault();

    const newItem = {
        name: document.getElementById("name").value,
        quantity: document.getElementById("quantity").value,
        price: document.getElementById("price").value
    };

    await fetch(API_URL, {
        method: "POST",
        headers: {
            "Content-Type": "application/json",
            "X-User-ID": userId
        },
        body: JSON.stringify(newItem)
    });

    // Clear form and reload table
    document.getElementById("addItemForm").reset();
    fetchItems();
});

// Save a change to the backend
async function saveEdit() {
    const id = document.getElementById("editId").value;

    const updatedItem = {
        name: document.getElementById("editName").value,
        quantity: parseInt(document.getElementById("editQuantity").value),
        price: parseFloat(document.getElementById("editPrice").value)
    };

    try {
        const response = await fetch(`${API_URL}/${id}`, {
            method: "PUT",
            headers: {
                "Content-Type": "application/json",
                "X-User-ID": userId
            },
            body: JSON.stringify(updatedItem)
        });

        if (response.ok) {
            fetchItems();

            // Hide the modal (pop-up edit window)
            const modalElement = document.getElementById('editItemModal');
            const modalInstance = bootstrap.Modal.getInstance(modalElement);
            modalInstance.hide();
        } else {
            alert("Failed to update item!");
        }
    } catch (error) {
        console.error("Error updating item:", error);
    }
}

// Handle deleting items
async function deleteItem(id) {
    if(confirm("Are you sure you want to delete this item?")) {
        await fetch(`${API_URL}/${id}`, {
            method: "DELETE",
            headers: {
                "X-USER-ID": userId
            }
        });
        fetchItems();
    }
}