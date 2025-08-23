
interface Compañero{
    var nombre_amigo: String?
    
    fun establecer_compañero(nombre: String): Boolean
    
    fun platicar_del_compañero(): String{
        return "Mi mejor amigo es ${nombre_amigo}"
    }
    
}

open class Animal(
        var especie: String,
        var cantidad_de_piernas: Int,
        var cantidad_ojos: Int
    ){
    var descripcion: String = ""
    var quien_establece_descripcion: String = ""
    fun establecer_descripcion_de_especie(descripcion: String, segun: String){
        this.descripcion = descripcion
        this.quien_establece_descripcion = segun
    }
}

class Ornitorrinco(var nombre: String, especie: String): 
        Animal(especie, 2, 2){
    fun saludar(): String{
        return "Hola, soy ${nombre} y soy de la especie ${especie}"
    }
    
    fun establecer_descripcion(descripcion: String, segun: String): Boolean{
        if(!quien_establece_descripcion.isEmpty()){
            return false
        }
        
        super.establecer_descripcion_de_especie(descripcion, segun)
        return true
    }
}

class Amigo(
        var nombre: String,
        especie: String): Animal(especie, 8, 8), Compañero{
    override var nombre_amigo: String? = null
    
    override fun establecer_compañero(nombre: String): Boolean{
        if(nombre_amigo == null){
            nombre_amigo = nombre
            return true
        }
        
        return false
    }
}



fun main(){
    val animal_local = Ornitorrinco("Perry", "Mamifero")
    
    val amigo_local = Amigo("Pepe", "Anfibio")
    //.  (Pepe)
    val amigo_de_amigo_local = Amigo("Willy", "Mamifero")
    //.   (Willy)
    
    amigo_local.establecer_compañero(amigo_de_amigo_local.nombre)
    
    println(amigo_local.platicar_del_compañero())
    
    println(animal_local.saludar())
    if(animal_local.establecer_descripcion("MAmifero semidesarrollado", "Carl")){
        println("Se logro estabelcer la descripcion")
    }
    else {
        println("No se logro establecer la descripcion")
    }
    
    println(animal_local.descripcion)
}
