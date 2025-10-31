package test;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class Todo {
	
	public static Map<String,Double> converter (List<List<Student>> student){
		
		
		return student.stream().flatMap(list->list.stream()).collect(Collectors.toMap(s->s.getName(),s->s.getPercentage()));
		
//		List<Student> flatlist = student.stream().flatMap(list->list.stream()).collect(Collectors.toList());
//		
//		Set<Integer> dup = new HashSet();
//		for(Student b:flatlist) {
//			dup.add(b.getIdentifier());
//		}
//		
//		
//		return flatlist.stream().collect(Collectors.toMap(s->s.getName(), s->s.getPercentage()));
//		
//		
			
	}
 
}
