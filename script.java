
function selectSubject(subject) {
    alert(subject + " section selected! More learning material will be added soon.");
}

function openTutor() {
    // Replace this with your published Dify Web App URL.
    const tutorURL = "PASTE_YOUR_DIFY_WEB_APP_URL_HERE";

    if (tutorURL.startsWith("https://")) {
        window.open(tutorURL, "_blank");
    } else {
        alert("Please add your published Dify Web App URL in script.js");
    }
}
