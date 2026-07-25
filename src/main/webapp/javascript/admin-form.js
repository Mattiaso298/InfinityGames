var categoria= false;
var nome= false;
var descrizione= false;
var prezzo= false;
var sconto= false;
var img= false;
var video = false;

function validaCat() {
    var input = document.getElementById("categorie");
//    var input = document.forms['admin-form']['categorie'];
    if (input != null) {
        categoria = true;
    }
    valida();
}
function validaNome() {

    var input = document.getElementById("nome");
//    var input = document.forms['admin-form']['nome'];
    if (input != null){
             nome = true;
    }
    valida();
}

function validaDesc() {


    var input = document.getElementById("descrizione");
//    var input = document.forms['admin-form']['descrizione'];
    if (input!= null) {
        descrizione = true;
    }
    valida();
}
function validaSconto() {

    var input = document.getElementById("sconto");
//    var input = document.forms['admin-form']['sconto'];
    if (input != null) {
        sconto = true;
    }
    valida();
}
function validaImg() {

    var input = document.getElementById("file");
//    var input = document.forms['admin-form']['file'];
    if (input != null) {
        img = true;
    }
    valida();
}
function validaPrezzo() {

    var input = document.getElementById("prezzoCent");
//    var input = document.forms['admin-form']['prezzoCent'];
    if (input!= null) {
        prezzo = true;
    }
    valida();
}
function validaVideo() {

    var input = document.getElementById("video");
//    var input = document.forms['admin-form']['video'];
    if (input != null) {
        video = true;
    }
    valida();
}
function valida() {

    if (categoria && nome && descrizione && prezzo && sconto && img && video) {

        document.getElementById("modifica").disabled = false;
        document.getElementById("notifica").innerHTML="";

    } else {
        document.getElementById("modifica").disabled = true;
        document.getElementById("notifica").innerHTML = "inserisici tutti i campi";
    }
}

/* ADMIN EVIDENZA: */
function controllaDuplicati(selectModificato) {
    var selects = document.getElementsByName("prod1")[0];
    var select2 = document.getElementsByName("prod2")[0];
    var select3 = document.getElementsByName("prod3")[0];
    var select4 = document.getElementsByName("prod4")[0];

    if (!selects || !select2 || !select3 || !select4) {
        return true;
    }

    var values = [
        selects.value,
        select2.value,
        select3.value,
        select4.value
    ];

    // Controlla duplicati
    for (var i = 0; i < values.length; i++) {
        for (var j = i + 1; j < values.length; j++) {
            if (values[i] !== "" && values[i] === values[j]) {
                alert("Non puoi selezionare lo stesso prodotto due volte!");
                selectModificato.value = "";
                return false;
            }
        }
    }
    return true;
}

function aggiornaSelect() {
    var selects = document.getElementsByName("prod1")[0];
    var select2 = document.getElementsByName("prod2")[0];
    var select3 = document.getElementsByName("prod3")[0];
    var select4 = document.getElementsByName("prod4")[0];

    if (!selects || !select2 || !select3 || !select4) {
        return true;
    }

    var valoriSelezionati = [
        selects.value,
        select2.value,
        select3.value,
        select4.value
    ];

    // Per ogni select, disabilita le opzioni già selezionate negli altri campi
    var selectsArray = [selects, select2, select3, select4];

    for (var s = 0; s < selectsArray.length; s++) {
        var selectCorrente = selectsArray[s];
        var valoreCorrente = selectCorrente.value;

        // Scansiona tutte le option
        for (var i = 0; i < selectCorrente.options.length; i++) {
            var option = selectCorrente.options[i];
            var valoreOpzione = option.value;

            // Se il valore è selezionato in un altro select e non è quello corrente
            if (valoreOpzione !== "" && valoreOpzione !== valoreCorrente) {
                var trovato = false;
                for (var j = 0; j < selectsArray.length; j++) {
                    if (j !== s && selectsArray[j].value === valoreOpzione) {
                        trovato = true;
                        break;
                    }
                }
                option.disabled = trovato;
            } else {
                option.disabled = false;
            }
        }
    }
}


window.onload = function() {
    aggiornaSelect();
};