const API_URL = "http://localhost:8080/students";


// ===============================
// LOAD ALL STUDENTS
// ===============================
async function loadStudents() {

    try {

        const response = await fetch(API_URL);

        if (!response.ok) {
            throw new Error("Failed to fetch students");
        }

        const result = await response.json();

        const students = result.data || result;

        const tableBody =
            document.getElementById("studentTableBody");

        tableBody.innerHTML = "";

        students.forEach(student => {

            const row = document.createElement("tr");

            row.innerHTML = `
                <td>${student.id}</td>
                <td>${student.name}</td>
                <td>${student.email}</td>
                <td>${student.course}</td>

                <td>
                    <button
                        class="action-btn edit-btn"
                        onclick="editStudent(${student.id})">
                        Edit
                    </button>

                    <button
                        class="action-btn delete-btn"
                        onclick="deleteStudent(${student.id})">
                        Delete
                    </button>
                </td>
            `;

            tableBody.appendChild(row);
        });

    } catch (error) {

        console.error(error);

        alert(
            "Could not connect to backend. " +
            "Make sure Spring Boot is running."
        );
    }
}


// ===============================
// ADD STUDENT
// ===============================
document
    .getElementById("studentForm")
    .addEventListener("submit", async function(event) {

        event.preventDefault();

        const student = {

            id: Number(
                document.getElementById("id").value
            ),

            name:
                document.getElementById("name").value,

            email:
                document.getElementById("email").value,

            course:
                document.getElementById("course").value
        };

        try {

            const response = await fetch(API_URL, {

                method: "POST",

                headers: {
                    "Content-Type": "application/json"
                },

                body: JSON.stringify(student)
            });

            if (!response.ok) {
                throw new Error("Failed to add student");
            }

            alert("Student added successfully!");

            document
                .getElementById("studentForm")
                .reset();

            loadStudents();

        } catch (error) {

            console.error(error);

            alert("Failed to add student.");
        }
    });


// ===============================
// DELETE STUDENT
// ===============================
async function deleteStudent(id) {

    const confirmDelete =
        confirm("Are you sure you want to delete this student?");

    if (!confirmDelete) {
        return;
    }

    try {

        const response = await fetch(
            `${API_URL}/${id}`,
            {
                method: "DELETE"
            }
        );

        if (!response.ok) {
            throw new Error("Failed to delete student");
        }

        alert("Student deleted successfully!");

        loadStudents();

    } catch (error) {

        console.error(error);

        alert("Failed to delete student.");
    }
}


// ===============================
// EDIT STUDENT
// ===============================
async function editStudent(id) {

    try {

        const response =
            await fetch(`${API_URL}/${id}`);

        if (!response.ok) {
            throw new Error("Student not found");
        }

        const student = await response.json();

        document.getElementById("id").value =
            student.id;

        document.getElementById("name").value =
            student.name;

        document.getElementById("email").value =
            student.email;

        document.getElementById("course").value =
            student.course;

        alert(
            "Student details loaded. " +
            "Edit the details and click Add Student."
        );

        // Change button text
        const button =
            document.querySelector("#studentForm button");

        button.textContent = "Update Student";

        // Change form behavior
        document
            .getElementById("studentForm")
            .dataset.editing = "true";

    } catch (error) {

        console.error(error);

        alert("Failed to load student.");
    }
}


// ===============================
// UPDATE STUDENT
// ===============================
document
    .getElementById("studentForm")
    .addEventListener("submit", async function(event) {

        // This listener is intentionally handled
        // below by checking editing mode.

    });


// Replace the original submit behavior
document
    .getElementById("studentForm")
    .onsubmit = async function(event) {

        event.preventDefault();

        const form =
            document.getElementById("studentForm");

        const id =
            Number(document.getElementById("id").value);

        const student = {

            name:
                document.getElementById("name").value,

            email:
                document.getElementById("email").value,

            course:
                document.getElementById("course").value
        };


        try {

            let response;

            if (form.dataset.editing === "true") {

                // UPDATE
                response = await fetch(
                    `${API_URL}/${id}`,
                    {
                        method: "PUT",

                        headers: {
                            "Content-Type": "application/json"
                        },

                        body: JSON.stringify(student)
                    }
                );

            } else {

                // ADD
                response = await fetch(
                    API_URL,
                    {
                        method: "POST",

                        headers: {
                            "Content-Type": "application/json"
                        },

                        body: JSON.stringify({
                            id: id,
                            ...student
                        })
                    }
                );
            }


            if (!response.ok) {
                throw new Error("Request failed");
            }


            if (form.dataset.editing === "true") {

                alert("Student updated successfully!");

            } else {

                alert("Student added successfully!");
            }


            form.reset();

            form.dataset.editing = "false";

            const button =
                document.querySelector("#studentForm button");

            button.textContent = "Add Student";

            loadStudents();


        } catch (error) {

            console.error(error);

            alert("Operation failed.");
        }
    };


// ===============================
// INITIAL LOAD
// ===============================
loadStudents();