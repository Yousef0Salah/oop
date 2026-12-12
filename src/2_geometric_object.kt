import kotlin.math.sqrt

fun main(){
    val triangleOne : GeometricObject = Triangle(side1 = 5.0, side2 = 6.0, side3 = 7.0)
    val triangleTwo : GeometricObject = Triangle(color = "black",filled = true,side1 = 3.0, side2 = 4.0, side3 = 5.0)
    //---------------
    val rectangleOne : GeometricObject = Rectangle(height = 2.0, width = 6.0)
    val rectangleTow : GeometricObject = Rectangle(color = "red",filled = true,height = 3.0, width = 9.0)
//----------------------
    println("============Triangle===========")
    println(triangleOne.toString())
    println("Area = ${triangleOne.getArea()}")
    println("Perimeter =  ${triangleOne.getPerimeter()}")
    println("====================")
    println(triangleTwo.toString())
    println("Area = ${triangleTwo.getArea()}")
    println("Perimeter =  ${triangleTwo.getPerimeter()}")
//--------------------
    println("============Rectangle===========")
    println(rectangleOne.toString())
    println("Area = ${rectangleOne.getArea()}")
    println("Perimeter =  ${rectangleOne.getPerimeter()}")
    println("====================")
    println(rectangleTow.toString())
    println("Area = ${rectangleTow.getArea()}")
    println("Perimeter =  ${rectangleTow.getPerimeter()}")
}

open  class  GeometricObject(val color: String = "white",val filled: Boolean = false){


   constructor(): this("white",false)

    override fun toString(): String {
        return "Color : $color , Filled : $filled"
    }

    open fun getArea(): Double{
        return 0.0
    }
    open fun getPerimeter(): Double{
        return 0.0
    }
}

class Triangle(color: String ,filled: Boolean , val side1 : Double = 1.0 ,val side2 : Double = 1.0 ,val side3 : Double = 1.0) : GeometricObject(color= color ,filled = filled){

    constructor(side1: Double,side2: Double,side3: Double) : this(color = "white", filled=false,side1, side2, side3)

    override fun getArea(): Double {
        val s = (side1+side2+side3)/2
        return sqrt(s*(s-side1)*(s-side2)*(s-side3))
    }

    override fun getPerimeter(): Double {
        return side1+side2+side3
    }

    override fun toString(): String {
        return "Triangle: side1 = $side1, side2 = $side2,side3 = $side3"+"\n"+super.toString()
    }
}

class  Rectangle(color: String,filled: Boolean,val height : Double = 1.0, val width : Double = 1.0): GeometricObject(color = color,filled = filled){

    constructor(height: Double,width: Double):this(color = "white", filled = false, height, width)
    override fun getArea(): Double {

        return height*width
    }

    override fun getPerimeter(): Double {
        return 2*(height+width)
    }

    override fun toString(): String {
        return "Rectangle: height = $height, width = $width"+"\n"+super.toString()
    }
}