#include<iostream>
#include<climits>
#include<vector>
#include "RandomVec.hpp"

using namespace std;

void troca(vector<int>& A, int a, int b){
    int t = 0;
    t = A[a];
    A[a] = A[b];
    A[b] = t;
}

void BubbleSort(vector<int> A, int tam){

    for(int i = tam-1; i > 0; i--){
        
        for(int j = 0; j < i; j++){
            
            if(A[j] > A[j+1]){

                troca(A,j,j+1);
            
            }
        }
    }

}

int particiona(vector<int>& A, int a, int b){

    int x = A[a];

    while(a < b){
        while(A[a] < x){
            a++;
        }
        while(A[b] > x){
            b--;
        }

        troca(A,a,b);
    }

    return a;
}

void QuickSort(vector<int>& A, int a, int b){

if(a<b){
    int Ipivo = particiona(A,a,b);
    QuickSort(A,a,Ipivo-1);
    QuickSort(A, Ipivo+1, b);
    }

}


void Merge(vector<int> A, int p, int q, int r){
    int n1 = q - p + 1;
    int n2 = r -q;

    int L[n1+1];
    int R[n2+1];

    for(int i = 0; i < n1 ; i++){
        L[i] = A[p+i];
       
        
    }
    for(int j = 0; j < n2 ; j++ ){
        R[j] = A[q + j + 1];
       
    }

    L[n1] = INT_MAX;
    R[n2] = INT_MAX;


    int i = 0;
    int j = 0;

    for(int k = p; k <= r; k++){
        if(L[i] <= R[j]){
            A[k] = L[i];
            i++;
        }
        else{
            A[k] = R[j];
            j++;
        }
    
    }

}

void MergeSort(vector<int> A, int p, int r){
    if(p < r){
        int q = (p+r)/2;
        MergeSort(A,p,q);
        MergeSort(A,q+1,r);
        Merge(A,p,q,r);
    }

}


int main(){
    int B[] = {4,7,3,9,0,1};
    int tamB = sizeof(B)/sizeof(B[0]); 

    int Q[] = {5,9,2,11,0,1};
    int tamQ = sizeof(Q)/sizeof(Q[0]);

    int M[] = {48,71,34,90,2,13,};
    int tamM = sizeof(M)/sizeof(M[0]);

    vector<int> dez = rndmvec(100000,10);

    QuickSort(dez, 0, dez.size());

    
    /*
    BubbleSort(B,tamB);

    QuickSort(Q,0,tamQ);

    MergeSort(M,0,7);

    cout << endl << "--Bubble Sort----------------" << endl ;

    for(int i = 0; i < tamB; i++){
        cout << B[i]<< endl;
    }

    cout << endl << "---Quick Sort-----------------" << endl ;

    for(int i = 0; i < tamQ; i++){
        cout << Q[i]<< endl;
    }

    cout << endl << "---Merge Sort-----------------" << endl ;
    for(int i = 0; i < tamM; i++){
        cout << M[i]<< endl;
    }
        */
}