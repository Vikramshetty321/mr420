package com.mr420;

import java.util.Scanner;
public class frequency1 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the name");
		String st=sc.nextLine();
		int freq[]=new int[26];
		char ch[]=st.toCharArray();
		for(int i=0; i<ch.length;i++) {
			if(ch[i]>='A' && ch[i]<='Z') {
				freq[ch[i]-'A']++;
				
			}
			else if(ch[i]>='a'&& ch[i]<='z') {
				freq[ch[i]-'a']++;
			}
		}
		for(int i=0;i<26;i++) {
			if(freq[i]!=0)
				System.out.println((char)(i+65)+"---->"+freq[i]);
		}
		
	} 
	}



