package variable

fun main() {
    var name: String = "Koo"
//  name = null // 빨간 줄 뜨면서 컴파일 에러 발생

    var nullableName: String? = "Lee" // nullable String 타입으로 선언
    nullableName = null // 빨간 줄 발생 X 컴파일 에러 발생 X
//  println(nullableName.length) // 컴파일 에러 발생 O 빨간 줖 발생 O

    // 조건문을 통해 null 확인하기
    if (nullableName != null) {
        println(nullableName.length)
    }

    // ?. 연산자로 안전하게 호출
    println(nullableName?.length) // nullbleName이 null이면 null 출력 아니면 문자열 길이 출력

    // ?: 연산자로 안전하게 호출 (변수에 null이 할당되어 있으면 초기값을 설정하게 한다.)
    var nullableNameLength = nullableName?.length ?: 0 // null이면 0 할당
    println("nullableNameLength == ${nullableNameLength}")

    // !! 연산자 활용 (개발자가 해당 변수는 절대 null이 아니라는 것을 지정하는 것, 컴파일 에러는 안나지만 실행하면 NPE 발생)
//  println(nullableName!!.length) // 웬만하면 사용 X
}