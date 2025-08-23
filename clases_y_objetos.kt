data class Carrera(val nombre: String, val instituto: String)


class Poder(val nombre: String){
    fun puede_volar(): String{
        return("En efecto puede volar")
    }
    
}

class Estudiante(
        val matricula: Int,
        var nombre: String,
        val carrera: Carrera,
        var apellidos: String = "NO tiene xadres",
        val correo_de_contacto: String = "Ni en su casa lo conocen",
        val poderes: List<Poder> = emptyList(),
        
){
    fun obtener_correo(alumnos: String = "nombre secundario"): String{
        return "al${matricula}@alumnos.uacj.mx"
    }
    
    fun duplicar(): Estudiante{
        return Estudiante(matricula, nombre, carrera, apellidos, correo_de_contacto)
    }
}

fun main(){
    val ddmi: Carrera = Carrera("Diseño Digital de Medios Itneractivos", "IADA")
    val diseño = ddmi.copy()
    
    val estudiante_1 = Estudiante(123456, "Merengano", ddmi);
    val estudiante_2 = estudiante_1.duplicar()
    val estudiante_3 = estudiante_1
    
    if(ddmi == diseño){
        println("Son el mismo objeto")
    }
    else {
        println("Son diferentes")
    }
    /*
    if(estudiante_2 == estudiante_3){
        println("Son el mismo objeto")
    }
    else {
        println("Son diferentes")
    }*/
    

    println("El correo de ${estudiante_1.nombre} es ${estudiante_1.obtener_correo()}")
}


