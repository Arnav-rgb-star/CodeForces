# Topological Sort

## Difficulty: Medium

## Platform: GeeksForGeeks

## Problem Link
[View Problem](https://www.geeksforgeeks.org/problems/topological-sort/1)

## Solved On
28 Dec 2026 at 03:52 pm

<h2><a href="https://www.geeksforgeeks.org/problems/topological-sort/1">Topological Sort</a></h2><h3>Difficulty Level: Medium</h3><hr><p><span style="font-size: 14pt;">Given a Directed Acyclic Graph (DAG) with <strong>v</strong> vertices numbered from 0 to v - 1, represented by an adjacency list <strong>adj[][]</strong>, return a topological ordering of its vertices.</span></p><p><span style="font-size: 14pt;">A topological ordering is a linear ordering of vertices such that for every directed edge u -&gt; v, vertex u appears before vertex v in the ordering.</span></p><p><span style="font-size: 14pt;"><strong>Note: </strong>Multiple valid topological orderings may exist. Any valid ordering is accepted.</span></p><p><span style="font-size: 14pt;"><strong>Examples:</strong></span></p><pre><span style="font-size: 14pt;"><strong>Input: </strong>adj[][] = [[], [0], [0], [0]]</span><br><span style="font-size: 14pt;"><img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/700255/Web/Other/blobid0_1744196747.jpg" width="330" height="247"></span><br><span style="font-size: 14pt;"><strong>Output: </strong>[3, 2, 1, 0]<strong><br></strong></span><span style="font-size: 14pt;"><strong>Explanation</strong>: Other valid Topological orders for the given graph are </span><span style="font-size: 14pt;">[1, 2, 3, 0], </span><span style="font-size: 14pt;">[2, 3, 1, 0], etc</span></pre><pre><span style="font-size: 14pt;"><strong style="font-size: 14pt;">Input: </strong><span style="font-size: 14pt;"><span style="font-size: 18.6667px;">adj[][] = [[], [3], [3], [], [1, 0], [0, 2]]</span><br><img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/700255/Web/Other/blobid1_1744196789.jpg" width="361" height="269"><br></span><strong style="font-size: 14pt;">Output: </strong><span style="font-size: 14pt;">[4, 5, 0, 1, 2, 3]
</span><strong style="font-size: 14pt;">Explanation: </strong><span style="font-size: 14pt;">Other valid Topological orders of the graph are, [5, 2, 4, 0, 1, 3], [4, 1, 5, 2, 3, 0], etc</span></span></pre>