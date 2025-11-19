package collection.map;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class MapMain {
    public static void main(String[] args) {
        Map<String, Integer> studentMap = new HashMap<>();

        //학생 성적 데이터 추가
        studentMap.put("이대호", 72);
        studentMap.put("안철수", 100);
        studentMap.put("이준석", 97);
        studentMap.put("윤석열", 32);
        System.out.println(studentMap);

        //특정 학생 값 조회
        Integer result = studentMap.get("안철수");
        System.out.println("result = " + result);

        System.out.println("Key Set 활용");
        Set<String> keySet = studentMap.keySet();
        for (String key : keySet) {
            Integer value = studentMap.get(key);
            System.out.println("key = " + key + ", val" + value);
        }

        System.out.println("values 활용");
        Collection<Integer> values = studentMap.values();
        int ave = 0;
        for (Integer value : values) {
            System.out.println("value = " + value);
            ave += value / 4;
        }
        System.out.println("네 명의 평균값은? : " + ave);

        System.out.println("entrySet 활용 (entry : 키와 값이 쌍으로 이루어진 객체다.)");
        Set<Map.Entry<String, Integer>> entries = studentMap.entrySet();
        for (Map.Entry<String, Integer> entry : entries) {
            String key = entry.getKey();
            Integer value = entry.getValue();
            System.out.println("key = " + key + ", value = " + value);
        }
    }

}
