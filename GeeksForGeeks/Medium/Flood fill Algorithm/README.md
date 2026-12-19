# Flood fill Algorithm

## Difficulty: Medium

## Platform: GeeksForGeeks

## Problem Link
[View Problem](https://www.geeksforgeeks.org/problems/flood-fill-algorithm1856/1)

## Solved On
19 Dec 2026 at 10:09 pm

<h2><a href="https://www.geeksforgeeks.org/problems/flood-fill-algorithm1856/1">Flood fill Algorithm</a></h2><h3>Difficulty Level: Medium</h3><hr><p><span style="font-size: 14pt;">Given a 2D grid <strong>image[][]</strong>, where each image[i][j] represents the color of a pixel in the image. Also provided a coordinate <strong>(sr, sc) </strong>representing the starting pixel (row and column) and a new color value newColor.</span></p><p><span style="font-size: 14pt;">Your task is to perform a flood fill starting from the pixel (sr, sc), changing its color to newColor and the color of all the connected pixels that have the same original color. Two pixels are considered connected if they are adjacent horizontally or vertically (not diagonally) and have the same original color.</span></p><p><span style="font-size: 14pt;"><strong>Examples:</strong></span></p><pre><span style="font-size: 14pt;"><strong style="font-size: 18.6667px;">Input: </strong><span style="font-size: 18.6667px;">image[][] = [[1, 1, 1, 0], [0, 1, 1, 1], [1, 0, 1, 1]], sr = 1, sc = 2, newColor = 2<br><img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/705720/Web/Other/blobid0_1744378665.jpg" width="258" height="228"><br><strong>Output:</strong> [[2, 2, 2, 0], [0, 2, 2, 2], [1, 0, 2, 2]]<br><img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/705720/Web/Other/blobid1_1744378699.jpg" width="253" height="224"><br><strong>Explanation:</strong> Starting from pixel (1, 2) with value 1, flood fill updates all connected pixels (up, down, left, right) with value 1 to 2, resulting in [[2, 2, 2, 0], [0, 2, 2, 2], [1, 0, 2, 2]].</span></span></pre><pre><span style="font-size: 14pt;"><strong>Input: </strong>image[][] = [[0, 1, 0], [0, 1, 0]], sr = 0, sc = 1, newColor = 0
<strong>Output: </strong>[[0, 0, 0], [0, 0, 0]]
<strong>Explanation: </strong>Starting from pixel (0, 1) with value 1, flood fill changes all 4-directionally connected pixels with value 1 to 0, resulting in [[0, 0, 0], [0, 0, 0]]</span></pre>