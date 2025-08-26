package Array;
import java.util.Scanner;
public class SelectionSort{
	void Selection(int n,int arr[]){
		for(int i=0;i<n-1;i++) {
			for(int j=i+1;j<n;j++) {
				if(arr[i]>arr[j]) {
					int temp=arr[i]; 
					arr[i]=arr[j];
					arr[j]=temp;
					
				}
			}
		}
		
		
	}
	
	void BubbleSort(int n,int arr[]) {
		boolean swap=true;
		while(swap) {
			swap=false;
			for(int i=0;i<n-1;i++) {
				if(arr[i]>arr[i+1]) {
					int temp=arr[i]; 
					arr[i]=arr[i+1];
					arr[i+1]=temp;
					
				}
			}
		}
	}
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int arr[]=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		SelectionSort ss=new SelectionSort();
	     ss.Selection(n, arr);
		
		for(int i=0;i<n;i++) {
			System.out.println(arr[i]);
		}
		ss.BubbleSort(n, arr);
		for(int i=0;i<n;i++) {
			System.out.println(arr[i]);
		}
		sc.close();
	}
}