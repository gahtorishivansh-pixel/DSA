public class rain_water_trapping{


    public static int total(int height[],int n){

        int left_max[] = new int [n];
        int right_max[] = new int [n];
        int water[] = new int [n];

        int i, sum=0;




       left_max[0]=height[0];
       right_max[n-1]=height[n-1];

        for( i=1;i<n;i++){

            left_max[i] = Math.max(height[i],left_max[i-1]);

}
for( i=n-2;i>=0;i--){

    right_max[i] = Math.max(height[i],right_max[i+1]);


}

for(i=0;i<n;i++){

if(left_max[i]<right_max[i]){

    water[i] = left_max[i]-height[i];

    sum+=water[i];
    
   


    
}
else{

    water[i] = right_max[i]-height[i];
    sum+=water[i];
}
}

return sum;


 }

 public static void main(String args[]){

    int array[] = {4,2,0,6,3,2,5};

    int n = array.length;

    System.out.print(total(array,n));


 } 
}
