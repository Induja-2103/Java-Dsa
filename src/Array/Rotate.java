package Array;

public class Rotate{
	void AntiClock(int arr[],int n) {
		for(int r=0;r<n;r++) {
		int temp=arr[0];
		for(int i=0;i<arr.length-1;i++) {
			arr[i]=arr[i+1];
		}
		arr[arr.length-1]=temp;
		
	}
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
			}
	}
	void Clocks(int arr[],int n){
		
		for(int r=0;r<3;r++) {
			int temp=arr[arr.length-1];
		for(int i=arr.length-1;i>0;i--) {
			arr[i]=arr[i-1];
		}
		arr[0]=temp;
		}
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
			
		}
	}
	public static void main(String []args) {
		int arr[]= {1,2,3,4,5};
		int n=2;
		Rotate rt=new Rotate();
		System.out.println("Anti clock");
		rt.AntiClock(arr,n);
		System.out.println("clock");
		rt.Clocks(arr,n);
        
		
	}	
}