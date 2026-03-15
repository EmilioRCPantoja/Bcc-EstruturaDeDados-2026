#pragma once

using namespace std;

void troca(vector<int>& A, int a, int b){
    int t = 0;
    t = A[a];
    A[a] = A[b];
    A[b] = t;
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

void QuickSort(vector<int>& A, int IndInicial, int Tamanho){

if(IndInicial<Tamanho){
    int Ipivo = particiona(A,IndInicial,Tamanho);
    QuickSort(A,IndInicial,Ipivo-1);
    QuickSort(A, Ipivo+1,Tamanho);
    }

};