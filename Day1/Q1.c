#include<stdio.h>
int main()
{
    int n,count=0,max;
    printf("enter the value of n=");
    scanf("%d",&n);
    int a[n];
    for(int i=0;i<n;i++)
    {
        scanf("%d",&a[i];)
    }
    for(int i=0;i<n;i++)
    {
        if(a[i]==1)
        {
        count++;
        max=count;
        }
        else
        {
            count=0;
        }
    }
    printf("%d",count);
    return 0;

}