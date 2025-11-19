package collection.map;

import java.util.HashMap;
import java.util.Map;

public class MapMain3 {
    public static void main(String[] args) {
        Map<String, Integer> studentMap = new HashMap<>();

        //학생 성적 데이터 추가
        studentMap.put("문재인", 32);

        //학생이 없는 경우에만 추가
        if (!studentMap.containsKey("문재인")) {
            studentMap.put("추미애", 33);
        }

        System.out.println(studentMap);

        //학생이 없는 경우에만 추가1
        studentMap.putIfAbsent("문재인", 55); // 기존 문재인은 있기에 안 들어감.
        studentMap.putIfAbsent("이재명", 15);
        System.out.println(studentMap);
    }
}
