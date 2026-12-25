const analyseButton = document.getElementById("analyseButton");

analyseButton.addEventListener("click", function() {

    const location = document.getElementById("location").value;
    const date = document.getElementById("date").value;

    if (location === "" || date === "") {
        alert("Please enter a location and a date");
        return;
    }


});
