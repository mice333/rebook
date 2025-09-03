imgInp.onchange = evt => {
    const [file] = imgInp.files
    if (file) {
        blah.src = URL.createObjectURL(file)
        document.getElementById("blah").classList.remove("hidden")
        document.getElementById("imgInp").classList.add("hidden")
    }
}