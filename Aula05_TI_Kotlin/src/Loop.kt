//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val frutas = listOf("Maçã", "Banana", "Laranja", "Manga", "Uva")

    println("Lista de frutas:")
    for (fruta in frutas) {
        println(fruta)
    }

  for (i in 10 downTo 1 step 2){
      println("Contagem Regressiva = $i")
  }

    var contador = 0
    while (contador < 5){
        println("While Loop = $contador")
        contador++
    }

    var cont = 0
    do{
        println("Do While Loop = $cont")
        cont++
    }while (cont<0)
}