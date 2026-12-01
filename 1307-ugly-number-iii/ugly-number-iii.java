class Solution {
    int a;
    int b;
    int c;
    public long gcd(long a,long b){
        if(b==0){
            return a;
        }
        return gcd(b,a%b);
    }
    public long lcm(long a,long b){
        long g=gcd(a,b);
        return ((a/g)*b);
    }
    public long count(long val,long l1,long l2,long l3,long l){
    long cnt=(val/a)+(val/b)+(val/c)-(val/l1)-(val/l2)-(val/l3)+(val/l);
    return cnt;
    }
    public int nthUglyNumber(int n, int a, int b, int c) {
        this.a=a;
        this.b=b;
        this.c=c;
        long l1=lcm(a,b);
        long l2=lcm(b,c);
        long l3=lcm(c,a);
        long l=lcm(l1,c);
        // number count <a count <b count <c count
        long low=1;
        long high=2000000000;
        while(low<high){
            long mid=(low+high)/2;
            long cnt=count(mid,l1,l2,l3,l);
            if(cnt<n){
                low=mid+1;
            }else{
                high=mid;
            }
        }
        return (int)low;
    }
}