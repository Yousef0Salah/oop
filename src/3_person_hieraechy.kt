fun main(){
    val student1 : Student = Student(name = "Yousef", address = "Damietta")
    val student2 : Student = Student(name = "Ahmed", address = "Cairo")
    //----------------
    val teacher1 : Teacher = Teacher(name = "Mohamed", address = "Port Said")
    val teacher2 : Teacher = Teacher(name = "Mohamed", address = "Alexandria")


    println(student1.toString())
    student1.addCourseGrade("c++",90)
    student1.addCourseGrade("c#",80)
    student1.addCourseGrade("dart",95)
    student1.printGrades()
    println("Average grades: ${student1.getAverageGrades()}")
    //-------------------
    println(student2.toString())
    student2.addCourseGrade("c++",80)
    student2.addCourseGrade("php",85)
    student2.addCourseGrade("js",75)
    student2.printGrades()
    println("Average grades: ${student2.getAverageGrades()}")
    //----------------
    println(teacher1.toString())
    println(teacher1.addCourse("c++"))
    println(teacher1.addCourse("c++"))
    println(teacher1.addCourse("c#"))
    println(teacher1.removeCourse("c#"))
    //---------------
    println(teacher2.toString())
    println(teacher2.removeCourse("c#"))




}

open  class  Person(var name: String,var  address: String){
    override fun toString(): String {
        return "$name($address)"
    }
}

class Student(name: String,address: String) : Person(name, address){
    var numCourses: Int = 0
    val courses: MutableList<String> = mutableListOf()
    val grades : MutableList<Int> = mutableListOf()

    override fun toString(): String {
         return "Student: $name(${address})"
    }

    fun addCourseGrade(course: String,grade: Int){
        courses.add(course)
        grades.add(grade)
        numCourses++
    }

    fun printGrades(){
        for (i in courses.indices){
            println("Course: ${courses[i]} -> Grade = ${grades[i]}")
        }
    }

    fun  getAverageGrades(): Double{
        return grades.average()
    }

}

class Teacher(name: String,address: String) : Person(name, address){

    var numCourses: Int = 0
    val courses: MutableList<String> = mutableListOf()

    override fun toString(): String {
        return "Teacher: $name(${address})"
    }

    fun addCourse(course: String): Boolean{
        if (courses.contains(course.lowercase())){
            return false
        }else{
            courses.add(course.lowercase())
            numCourses++
            return true
        }
    }

    fun removeCourse(course: String): Boolean{
        if (courses.contains(course.lowercase())){
            courses.remove(course.lowercase())
            numCourses--
            return true
        }else{
            return false
        }
    }
}