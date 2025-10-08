fun main() {
    val pessoa1 = Pessoa(nome="Gabriel", idade=19)
    val pessoa2 = Pessoa(nome="Fabiola", idade=22)

    println("Nome da pessoa 01 - ${pessoa1.nome}")
    pessoa1.apresentar()
    pessoa2      .apresentar()
}

class Pessoa(val nome: String, var idade: Int){
    fun apresentar(){
        println("Olá, meu nome é $nome e eu tenho $idade anos!")
    }
}