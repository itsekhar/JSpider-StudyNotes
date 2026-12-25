class Bank {
  #balance = 1000;
  #accountNo = 916370097465;
  #pin = 6969;
  constructor(UserName, Aadhar, Min_Bal) {
    this.UserName = UserName;
    this.Aadhar = Aadhar;
    this.#balance = Min_Bal;
  }
  getBalance() {
    console.log(this.#balance);
  }
  #verifyAccount(AccNo) {
    return this.#accountNo === AccNo;
  }
  #verifyPin(pin) {
    return this.#pin === pin;
  }
  #verifyBalance(amount) {
    this.#balance >= amount;
  }
  #updateBalance(amount) {
    this.#balance -= amount;
  }
  withDraw(accno, pin, amount) {
    const res = this.#verifyAccount(accno);
    if (!res) return "Invalid Account Number";
    const pinstatus = this.#verifyPin(pin);
    if (!pinstatus) return "Invalid Pin";
    const balanceStatus = this.#verifyBalance(amount);
    if (!balanceStatus) return "Insufficent balance";
    this.#updateBalance(amount);
    return `Take your money ${amount}`;
  }

  //   deposite(money) {
  //     this.#balance += money;
  //     console.log(money + " Money Deppsited");
  //   }
}


const u1=new Bank ("itSekhar", "123456", 100000)
console. log(u1)
u1.getBalance()
console. log(u1.withDraw(916370097465,6969,500))
u1.getBalance()
// const ICIC = new Bank();
// console.log(ICIC.balance);
// console.log(ICIC.getBalance);
// ICIC.deposite(5000);
