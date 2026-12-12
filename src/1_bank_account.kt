fun main(){
     val accountOne : BankAccount = BankAccount(accountID = "111",1000.0)
    val accountTwo : BankAccount = BankAccount("222")

    accountOne.deposit(500.0)
    accountOne.withdraw(400.0)
    accountOne.withdraw(2000.0)

}

    class BankAccount(val accountID : String,var balance : Double,){

        constructor(accountID: String): this(accountID,0.0)
        init {
            println("Account $accountID created with balance: $balance")
        }
        fun deposit(amount: Double){
            if (amount>0 ){
                balance = balance+amount
                println("Deposited $amount -> New balance $balance")
            }else{
                println("please enter amount great than zero")
            }
        }
        fun  withdraw(amount: Double){
           if (amount>0) {
                if (balance - amount >= 0) {
                    balance = balance - amount
                    println("withdraw $amount -> New balance $balance")
                }else{
                    println("Error: Insufficient to withdraw $amount")
                }
            }else{
               println("please enter amount great than zero")
           }
        }


    }
