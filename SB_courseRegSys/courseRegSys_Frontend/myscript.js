function showAllCourses() {
    fetch('http://localhost:8080/courses')
    .then((response)=>response.json())
    .then((courses)=>{
        const datatable=document.getElementById("coursetable");
        courses.forEach(course=>{
            var row=`<tr>
            <td>${course.course_id}</td>
            <td>${course.CourseName}</td>
            <td>${course.Trainer}</td>
            <td>${course.durationInWeek}</td>
            </tr>`;
            datatable.innerHTML+=row;
        });
    });     
    
}
function showAllEnrolledCourses(){
    fetch('http://localhost:8080/course/enrolled')
    .then((response)=>response.json())
    .then((courses)=>{
        const datatable=document.getElementById("studentTable");
        courses.forEach(course=>{
            var row=`<tr>
            <td>${course.student_id}</td>
            <td>${course.student_name}</td>
            <td>${course.email}</td>
            <td>${course.course_name}</td>
            </tr>`;
            datatable.innerHTML+=row;
        });
    });     
}