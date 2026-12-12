fun main(){
    val rectangle : Shape = RectangleShape(color = "black", width = 3, length = 2)
    val triangle : Shape = TriangleShape(color = "blue", base = 7, height = 10)


    println(rectangle.toString())
    println("Area : ${rectangle.getArea()}")
    //------------------
    println(triangle.toString())
    println("Area : ${triangle.getArea()}")
}

 abstract  class Shape(var color: String){
     abstract fun getArea(): Double
     override fun toString(): String {
         return color
     }
}

class RectangleShape(color: String,var length:Int, var width:Int) : Shape(color){
    override fun getArea(): Double {
        return (length*width).toDouble()
    }

    override fun toString(): String {
        return "Rectangle : color: $color , Length = $length , Width = $width"
    }
}

class TriangleShape(color: String,var base:Int , var height: Int) : Shape(color){
    override fun getArea(): Double {
        return (0.5*base*height)
    }

    override fun toString(): String {
        return "Triangle : color: $color , Base = $base , Height = $height"
    }
}