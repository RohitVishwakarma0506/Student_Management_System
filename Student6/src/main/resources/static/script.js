const BASE_URL = "http://localhost:8080/student6";

window.onload = function () {
    loadStudents();
};

function saveStudent() {

    const student = {
        studentName: document.getElementById("studentName").value,
        studentEmail: document.getElementById("studentEmail").value,
        studentNo: document.getElementById("studentNo").value,
        studentId: document.getElementById("studentId").value
    };

    fetch(BASE_URL, {

        method: "POST",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify(student)

    })

        .then(response => response.json())

        .then(data => {

            alert("Student Saved Successfully");

            clearForm();

            loadStudents();

        });

}



function loadStudents() {

    fetch(BASE_URL)

        .then(response => response.json())

        .then(data => {

            let table = "";

            data.forEach(student => {

                table += `

<tr>

<td>${student.studentName}</td>

<td>${student.studentEmail}</td>

<td>${student.studentNo}</td>

<td>${student.studentId}</td>

<td>

<button class="edit-btn"
onclick="editStudent('${student.studentName}',
'${student.studentEmail}',
'${student.studentNo}',
'${student.studentId}')">

Edit

</button>

<button class="delete-btn"

onclick="deleteStudent('${student.studentId}')">

Delete

</button>

</td>

</tr>

`;

            });

            document.getElementById("studentTable").innerHTML = table;

        });

}



function editStudent(name,email,no,id){

document.getElementById("studentName").value=name;

document.getElementById("studentEmail").value=email;

document.getElementById("studentNo").value=no;

document.getElementById("studentId").value=id;

}



function updateStudent(){

const student={

studentName:document.getElementById("studentName").value,

studentEmail:document.getElementById("studentEmail").value,

studentNo:document.getElementById("studentNo").value,

studentId:document.getElementById("studentId").value

};

fetch(BASE_URL,{

method:"PUT",

headers:{

"Content-Type":"application/json"

},

body:JSON.stringify(student)

})

.then(res=>res.json())

.then(data=>{

alert("Student Updated Successfully");

clearForm();

loadStudents();

});

}



function deleteStudent(id){

fetch(BASE_URL+"/"+id,{

method:"DELETE"

})

.then(res=>res.text())

.then(msg=>{

alert(msg);

loadStudents();

});

}



function clearForm(){

document.getElementById("studentName").value="";

document.getElementById("studentEmail").value="";

document.getElementById("studentNo").value="";

document.getElementById("studentId").value="";

}