fun main() {

    println("=== Simple Banking Application ===")
    println("Select account category:")
    println("1. Personal Debit")
    println("2. Personal Credit")
    println("3. Business Checking")

    var accountType = ""
    var userChoice = 0

    while (accountType == "") {
        println("Enter option (1, 2 or 3)")
        userChoice = (1..4).random()
        println("Chosen option: ${userChoice}")

        when (userChoice) {
            1 -> accountType = "debit"
            2 -> accountType = "credit"
            3 -> accountType = "checking"
            else -> continue
        }
    }

    println("Account successfully created: ${accountType.uppercase()}")

    var accountBalance = (100..5000).random()

    if (accountType == "credit") {
        accountBalance = -(500..3000).random()
        println("Credit account balance (debt): ${accountBalance} USD")
    }

    println("Initial balance: ${accountBalance} USD")

    val money = (50..1500).random()
    println("Transaction amount generated: ${money} USD")

    fun withdraw(amount: Int): Int {
        accountBalance -= amount
        println("Withdrawal completed: ${amount} USD. New balance: ${accountBalance} USD")
        return amount
    }

    fun debitWithdraw(amount: Int): Int {
        if (accountBalance <= 0) {
            println("Insufficient funds!")
            return 0
        } else if (amount > accountBalance) {
            println("Transaction denied. Available balance: ${accountBalance} USD")
            return 0
        } else {
            return withdraw(amount)
        }
    }

    fun deposit(amount: Int): Int {
        accountBalance += amount
        println("Deposit completed: ${amount} USD. New balance: ${accountBalance} USD")
        return amount
    }

    fun creditDeposit(amount: Int): Int {
        if (accountBalance == 0) {
            println("Debt already cleared.")
            return 0
        } else if (accountBalance + amount > 0) {
            println("Payment exceeds debt. Current debt: ${accountBalance} USD")
            return 0
        } else if (amount == -accountBalance) {
            accountBalance = 0
            println("Credit fully repaid!")
            return amount
        } else {
            return deposit(amount)
        }
    }

    fun transfer(mode: String) {
        val transferAmount: Int

        when (mode) {
            "withdraw" -> {
                transferAmount = if (accountType == "debit") debitWithdraw(money) else withdraw(money)
                println("Withdrawn: ${transferAmount} USD")
            }
            "deposit" -> {
                transferAmount = if (accountType == "credit") creditDeposit(money) else deposit(money)
                println("Deposited: ${transferAmount} USD")
            }
            else -> return
        }
    }

    var isSystemOpen = true
    var option = 0

    while (isSystemOpen) {
        println("===== MENU =====")
        println("1. Show balance")
        println("2. Withdraw")
        println("3. Deposit")
        println("4. Exit")

        option = (1..4).random()
        println("Selected: ${option}")

        when (option) {
            1 -> println("Current balance: ${accountBalance} USD")
            2 -> transfer("withdraw")
            3 -> transfer("deposit")
            4 -> {
                isSystemOpen = false
                println("Application closed.")
            }
        }
    }
}
