package variable

fun main() {
    // 정수형 변수
    val one: Int = 1 // 코틀린에서의 Int는 Primitive타입이며 Integer는 Wrapper 객체 타입이다.
    val threeBillion: Long = 3000000000
    val oneLong = 1L // Long형 선언]
    val threeBillionUnderbar: Long = 3_000_000_000

    println("threeBillionUnderbar == $threeBillionUnderbar")

    // 실수형 변수 (소수점 존재, Float는 표현 범위가 적어 Double을 많이 사용)
    val pi: Double = 3.14
    val pi2 = 3.14 // 타입을 적지 않아도 실수형이 된다.
    val piFloat: Float = 3.14f // Float를 사용하는 경우에는 반드시 f를 기입해야한다.

    // Boolean
    val isAlive: Boolean = true

    // String
    val name: String = "Koo"

    // 문자열 사이에 변수를 선언
    val age: Int = 27
    val result: String = "이름은 ${name}이고, 나이는 ${age} 입니다."
    println(result)
    println("이름은 ${name}이고, 나이는 ${age} 입니다.")
}