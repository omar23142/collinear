/* *****************************************************************************
 *  Name:
 *  Date:
 *  Description:
 **************************************************************************** */

import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.StdDraw;
import edu.princeton.cs.algs4.StdOut;

import java.util.Arrays;

public class BruteCollinearPoints {
    private int line_number;
    private LineSegment[] array_Line = new LineSegment[1];

    public BruteCollinearPoints(Point[] points)    // finds all line segments containing 4 points
    {
        int n = points.length;
        line_number = 0;
        Arrays.sort(points);
        if (n == 0)
            throw new IllegalArgumentException("the array is empty");
        for (int i = 0; i < n; i++) {
            if (points[i] == null)
                throw new IllegalArgumentException("the array have a empty element");
            for (int j = i + 1; j < n; j++) {
                if (points[j] == null)
                    throw new IllegalArgumentException("the array have a empty element");
                if (points[i].equals(points[j]))
                    throw new IllegalArgumentException("the array have a simillar points");
            }
        }
        double slop1;
        double slop2;
        double slope3;
        int index = 0;
        Point small = new Point(0, 0);
        Point big = new Point(0, 0);

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++)
                for (int k = j + 1; k < n; k++)
                    for (int l = k + 1; l < n; l++) {
                        slop1 = points[i].slopeTo(points[j]);
                        slop2 = points[i].slopeTo(points[k]);
                        slope3 = points[i].slopeTo(points[l]);
                        if (slop1 == slop2 && slop1 == slope3 && slop2 == slope3) {

                            small = points[i];
                            big = points[i];
                            if (points[i].compareTo(points[j]) == -1)
                                small = points[i];
                            if (points[k].compareTo(small) == -1)
                                small = points[k];
                            if (points[l].compareTo(small) == -1)
                                small = points[l];
                            if (points[j].compareTo(big) == 1)
                                big = points[j];
                            if (points[k].compareTo(big) == 1)
                                big = points[k];
                            if (points[l].compareTo(big) == 1)
                                big = points[l];
                            if (points[i] == small) {
                                LineSegment line = new LineSegment(small, big);
                                line_number++;
                                int capacity = array_Line.length;
                                if (line_number == capacity) {
                                    LineSegment[] copy = new LineSegment[2 * capacity];
                                    for (int m = 0; m < capacity; m++)
                                        copy[m] = array_Line[m];
                                    array_Line = copy;
                                }
                                array_Line[line_number] = line;

                            }
                        }

                    }
        }


    }

    public int numberOfSegments() {
        // the number of line segments
        return line_number;
    }

    public LineSegment[] segments() {
        // the line segments
        // the line segments
        int index = 0;
        LineSegment[] nonNull_array_line = new LineSegment[line_number];
        for (LineSegment segment : array_Line) {
            if (segment != null)
                nonNull_array_line[index++] = segment;
        }
        return nonNull_array_line;
    }

    public static void main(String[] args) {

        // read the n points from a file
        In in = new In(args[0]);
        int n = in.readInt();
        Point[] points = new Point[n];
        for (int i = 0; i < n; i++) {
            int x = in.readInt();
            int y = in.readInt();
            points[i] = new Point(x, y);
        }

        // draw the points
        StdDraw.enableDoubleBuffering();
        StdDraw.setXscale(0, 32768);
        StdDraw.setYscale(0, 32768);
        for (Point p : points) {
            p.draw();
        }
        StdDraw.show();

        // print and draw the line segments
        BruteCollinearPoints collinear = new BruteCollinearPoints(points);
        for (LineSegment segment : collinear.segments()) {

            StdOut.println(segment);
            segment.draw();

        }
        StdDraw.show();
    }
}
