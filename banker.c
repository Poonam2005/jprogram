#include <stdio.h>

int main() {
    int p, r, i, j, k, count = 0;
    int alloc[10][10], max[10][10], need[10][10], avail[10], done[10] = {0}, safe[10];

    printf("Enter number of processes: ");
    scanf("%d", &p);
    printf("Enter number of resources: ");
    scanf("%d", &r);

    printf("Enter Allocation Matrix:\n");
    for (i = 0; i < p; i++)
        for (j = 0; j < r; j++)
            scanf("%d", &alloc[i][j]);

    printf("Enter Maximum Matrix:\n");
    for (i = 0; i < p; i++)
        for (j = 0; j < r; j++)
            scanf("%d", &max[i][j]);

    printf("Enter Available Resources:\n");
    for (i = 0; i < r; i++)
        scanf("%d", &avail[i]);

    // Calculate Need Matrix
    for (i = 0; i < p; i++)
        for (j = 0; j < r; j++)
            need[i][j] = max[i][j] - alloc[i][j];

    // Find Safe Sequence
    while (count < p) {
        int found = 0;
        for (i = 0; i < p; i++) {
            if (!done[i]) {
                for (j = 0; j < r; j++)
                    if (need[i][j] > avail[j]) break;

                if (j == r) {   // All needs satisfied
                    for (k = 0; k < r; k++)
                        avail[k] += alloc[i][k];

                    safe[count++] = i;
                    done[i] = 1;
                    found = 1;
                }
            }
        }
        if (!found) break;
    }

    if (count == p) {
        printf("\nSystem is in SAFE state.\nSafe Sequence: ");
        for (i = 0; i < p; i++)
            printf("P%d ", safe[i]);
    } else {
        printf("\nSystem is NOT in SAFE state!\n");
    }

    return 0;
}