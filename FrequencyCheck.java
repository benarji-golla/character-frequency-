package com;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
public class FrequencyCheck {
  public static void main(String[] args) {
	  ArrayList<Character> charList = new ArrayList<Character>(); 
	  Scanner sc = new Scanner(System.in);
	  for(int i=0; i<10; i++) {
		  System.out.println("please enter the element: ");
		  char c = sc.next().charAt(0);
		  charList.add(c);
	  }
	  System.out.println(charList);
	  
	  HashMap<Character,Integer> map = new HashMap<Character,Integer>();
	  
	  for(Character ch : charList) {
		  if(map.containsKey(ch)) {
			  int count = map.get(ch);
			  map.put(ch,count+1);
		  }
		  else {
			  map.put(ch, 1);
		  }
	  }
	  System.out.println(" frequency of each character: ");
	  for(Character key : map.keySet()) {
		  System.out.println(key+" --> "+map.get(key));
	  }
  }
}
