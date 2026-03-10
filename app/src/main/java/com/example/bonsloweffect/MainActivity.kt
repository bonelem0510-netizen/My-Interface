package com.example.bonsloweffect

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.bonsloweffect.ui.theme.BonsloweffectTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BonsloweffectTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(

                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
fun calculate(){
    //The calcutor function

    //Integer values
    var num1: Int = 10
    var num2: Int = 5



    //Arithmwtic Operations
    var sum = num1 + num2
    var sub = num1 - num2
    var mult = num1 * num2
    var divi = num1 / num2


    //Printing the result
    println("The sum of num1+num2 is : $sum")
    println("The sub of num1-num2 is : $sub")
    println("The mult of num1*num2 is : $mult")
    println("The divi of num1/num2 is : $divi")
}

fun main() {

    //Declaring an Integer

    var age: Int = 18

    //Declaring Double or Float
    var price: Double = 299.99

    //Declaring a Single Character
    var grade: Char = 'A'

    //Declaring String
    var name: String = "John"

    //Declaring Boolean
    var isStudent: Boolean = true

    //Printing all the variable to the result

    println("Age will be printed here : $age ")

    println("Price to be printed here : $price ")

    println("Grade will be printed here : $grade ")

    println("My name is : $name ")

    println("isStundent to be printed here : $isStudent")

    calculate()

}







@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    BonsloweffectTheme {
        Greeting("Android")
    }}
