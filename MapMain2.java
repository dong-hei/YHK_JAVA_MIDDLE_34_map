package collection.map;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class MapMain2 {
    public static void main(String[] args) {
        Map<String, Integer> studentMap = new HashMap<>();

        //학생 성적 데이터 추가
        studentMap.put("박근혜", 40);
        System.out.println(studentMap);

        studentMap.put("박근혜", 82); // 같은 키에 저장시 기존 값 교체
        System.out.println(studentMap);

        boolean containsKey = studentMap.containsKey("박근혜");
        System.out.println("containsKey = " + containsKey);

        //특정 학생의 값 삭제 (키와 밸류 둘다 삭제)
        studentMap.remove("박근혜");
        System.out.println(studentMap);
    }
}
