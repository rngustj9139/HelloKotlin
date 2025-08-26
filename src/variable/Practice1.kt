package variable

fun main() {
    /**
     * 자신의 이름, 나이, 이메일주소를 변수로 선언하고 출력해주세요.
     */
    val name: String = "Koo"
    val age: Int = 27 // 코틀린에서의 Int는 Primitive 타입이며, Integer는 Wrapper 객체 타입이다.
    val email: String = "mnb9139@gmail.com"

    println("이름은 ${name}이며, 나이는 ${age}, 이메일은 ${email} 입니다.")

    /**
     * 적절한 변수타입을 넣어주세요
     */
    val age2: Int = 10
    val pi: Double = 3.14
    val isPossible: Boolean = true
    val constructionCosts: Long = 5_000_000_000
    val name2: String = "Koo"
}