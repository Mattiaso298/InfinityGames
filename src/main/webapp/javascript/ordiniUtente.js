
function toggleOrdine(bottone) {
    var nextElement = bottone.nextElementSibling;

    if (nextElement.offsetHeight === 0) {
        nextElement.style.height = "auto";
        nextElement.style.padding = "10px";
        nextElement.style.border = "solid";
    } else {
        nextElement.style.height = "0px";
        nextElement.style.padding = "0px";
        nextElement.style.border = "none";
    }
}