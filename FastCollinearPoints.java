/* *****************************************************************************
 *  Name:
 *  Date:
 *  Description:
 **************************************************************************** */

import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.StdDraw;
import edu.princeton.cs.algs4.StdOut;

import java.util.Arrays;

public class FastCollinearPoints {
    private int line_number;
    private LineSegment[] array_Line = new LineSegment[4];
    private final double EPSILON = 1e-10;
     /*private int sameSlopePoint(Point[] slopSorted, Point refrence, Point endpoint) {
        int count = 0;
        int n = slopSorted.length;
        double slope;
        LineSegment line;
        for (int i = 0; i < n; i++) {
            if (refrence.slopeTo(slopSorted[i]) - refrence.slopeTo(slopSorted[i + 1]) < EPSILON) {
                count++;
                final Point start = slopSorted[i];
                if (count > 4 && slopSorted[i + 1] != endpoint) {
                    line = new LineSegment(start, slopSorted[i + 1]);
                    endpoint = slopSorted[i + 1];
                }

                else if (count == 4) {
                    line = new LineSegment(start, slopSorted[i + 1]);
                    endpoint = slopSorted[i + 1];
                }

            }
            else
                count = 0;

        }
        return count;
    }
    */

    public FastCollinearPoints(Point[] points) {
        // finds all line segments containing 4 or more points
        int n = points.length;
        line_number = 0;
        Point reference;
        LineSegment line;
        int index = 0;
        int index2 = 0;
        Point[] xy_sorted;
        Point[] slope_sorted;
        Point endpoint = null;
        xy_sorted = Arrays.copyOf(points, points.length);
        // Point[] xy_removed_ref;
        Point[] slope_removed_ref;
        Point[] line_point = new Point[2];
        int size;


        if (n == 0)
            throw new IllegalArgumentException("the array is empty");
        Arrays.sort(xy_sorted);
        slope_sorted = Arrays.copyOf(xy_sorted, points.length);
        for (int i = 0; i < n; i++) {
            if (points[i] == null)
                throw new IllegalArgumentException("the array have a empty element");
            if (i < n - 1 && xy_sorted[i].equals(xy_sorted[i + 1]))
                throw new IllegalArgumentException("the array have a simillar points");
        }


        if (points.length < 4)
            return;
        for (int i = 0; i < slope_sorted.length; i++) {
            reference = xy_sorted[i];
            Arrays.sort(slope_sorted, reference.slopeOrder());
            // xy_removed_ref = removeRefrence(xy_sorted, reference);
            slope_removed_ref = removeRefrence(slope_sorted, reference);

            int count = 1;
            int N = slope_removed_ref.length;
            double slope;
            Point start;
            int j = 0;

            // line_point = cheksize_point(line_point, index2);
            // line_point[index2] = reference;
            // index2++;

            for (int k = 0; k < N - 1; k++) {
                double slope1 = reference.slopeTo((slope_removed_ref[k]));
                double slope2 = reference.slopeTo(slope_removed_ref[k + 1]);
                if (Math.abs(slope1 - slope2) < EPSILON || (Double.isInfinite(slope1)
                        && Double.isInfinite(slope2))) {
                    line_point = cheksize_point(line_point, index2);
                    line_point[index2] = slope_removed_ref[k];
                    index2++;
                    line_point = cheksize_point(line_point, index2);
                    line_point[index2] = slope_removed_ref[k + 1];
                    index2++;
                }
                else {

                    if (index2 - 1 >= 3) {
                        // if (reference.compareTo(slope_removed_ref[j]) < 0) {
                        // start = reference;
                        line_point = cheksize_point(line_point, index2);
                        line_point[index2++] = reference;
                        line_point = remove_nullpointer(line_point, index2);
                        Arrays.sort(line_point);
                        start = line_point[0];
                        endpoint = line_point[line_point.length - 1];
                        if (start.compareTo(reference) == 0) {
                            line = new LineSegment(start, endpoint);
                            // index2 = 0;
                            // line_point = new Point[2];
                            line_number++;
                            cheksize(line_number);
                            array_Line[line_number] = line;
                            index++;
                        }
                    }
                    index2 = 0;
                    line_point = new Point[2];
                }
            }

            if (index2 >= 3) {
                line_point = cheksize_point(line_point, index2);
                line_point[index2++] = reference;
                line_point = remove_nullpointer(line_point, index2);
                Arrays.sort(line_point);
                start = line_point[0];
                Point end = line_point[line_point.length - 1];

                if (start.compareTo(reference) == 0) {
                    line = new LineSegment(start, end);
                    line_number++;
                    cheksize(line_number);
                    array_Line[line_number] = line;
                }
            }

            // index2 = 0;
            // line_point = new Point[2];

        }
        /*
        int j = 0;
        int count = 0;
        Point start;
        for (int i = 0; i < slope_sorted.length; i++) {
            reference = xy_sorted[i];
            xy_removed_ref = removeRefrence(xy_sorted, reference);
            slope_removed_ref = removeRefrence(slope_sorted, reference);
            int N = slope_removed_ref.length;
            while (j < N - 1) {
                double slope1 = reference.slopeTo((slope_removed_ref[j]));
                double slope2 = reference.slopeTo(slope_removed_ref[j + 1]);
                if (Math.abs(slope1 - slope2) < EPSILON) {
                    count++;
                    j++;

                    if (count >= 3 && endpoint != slope_removed_ref[j]) {
                        if (reference.compareTo(slope_removed_ref[j]) < 0) {
                            start = reference;
                            line = new LineSegment(reference, slope_removed_ref[j]);
                            endpoint = slope_removed_ref[j];
                            line_number++;
                            cheksize(index);
                            array_Line[index] = line;
                            index++;

                        }
                    }
                }
                else if (Double.isInfinite(slope1) && Double.isInfinite(slope2)) {
                    count++;
                    j++;
                    if (count >= 3 && endpoint != slope_removed_ref[j]) {
                        if (reference.compareTo(slope_removed_ref[j]) < 0) {
                            start = reference;
                            line = new LineSegment(reference, slope_removed_ref[j]);
                            endpoint = slope_removed_ref[j];
                            line_number++;
                            cheksize(index);
                            array_Line[index] = line;
                            index++;
                        }
                    }
                }
                else {

                    count = 1;
                    j++;
                }
            }
            if (count >= 3 && endpoint != slope_removed_ref[j]) {
                if (reference.compareTo(slope_removed_ref[N - 1]) < 0) {
                    line = new LineSegment(reference, slope_removed_ref[j]);
                    line_number++;
                    cheksize(index);
                    array_Line[index] = line;
                    index++;
                    endpoint = slope_removed_ref[j];
                }
            }
        }

        double slope1, slope2, slope3, slope4, slope5;
        for (int i = 0; i < slope_sorted.length; i++) {
            reference = xy_sorted[i];
            xy_removed_ref = removeRefrence(xy_sorted, reference);
            slope1 = reference.slopeTo(xy_removed_ref[0]);
            slope2 = reference.slopeTo(xy_removed_ref[xy_removed_ref.length - 1]);
            if (slope1 == slope2) {
                if (xy_sorted[i] != xy_sorted[n - 1])
                    line = new LineSegment(xy_sorted[i], xy_sorted[n - 1]);
                endpoint = xy_sorted[n - 1];
            }
            if (i < n - 5) {
                slope1 = reference.slopeTo(slope_sorted[i]);
                slope2 = reference.slopeTo(slope_sorted[i + 1]);
                slope3 = reference.slopeTo(slope_sorted[i + 2]);
                slope4 = reference.slopeTo(slope_sorted[i + 3]);
                slope5 = reference.slopeTo(slope_sorted[i + 4]);
                if (slope1 == slope2 && slope1 == slope3 && slope1 == slope4 && slope1 == slope5
                ) {
                    line = new LineSegment(xy_removed_ref[i], xy_removed_ref[i + 4]);
                    endpoint = xy_sorted[i + 4];
                    line_number++;
                    array_Line[index++] = line;
                }
                cheksize(index);
            }


            if (i < n - 4) {
                slope1 = reference.slopeTo(slope_sorted[i]);
                slope2 = reference.slopeTo(slope_sorted[i + 1]);
                slope3 = reference.slopeTo(slope_sorted[i + 2]);
                slope4 = reference.slopeTo(slope_sorted[i + 3]);
                if (slope1 == slope2 && slope1 == slope3 && slope2 == slope3) {
                    line = new LineSegment(xy_removed_ref[i], xy_removed_ref[i + 3]);
                    endpoint = slope_sorted[i + 3];
                    line_number++;
                    array_Line[index++] = line;
                }
                cheksize(index);
            }

        }
        */

    }


    private Point[] removeRefrence(Point[] array, Point refrence) {
        int n = array.length;
        Point[] removed = new Point[array.length - 1];
        int index = 0;
        for (int i = 0; i < n; i++)
            if (array[i] == refrence) {
                continue;
            }
            else {
                removed[index] = array[i];
                index++;
            }
        return removed;
    }

    private Point[] cheksize_point(Point[] array, int index) {
        int capacity = array.length;
        Point[] copy;
        if (index == capacity) {
            copy = new Point[2 * capacity];
            for (int j = 0; j < capacity; j++)
                copy[j] = array[j];
            array = copy;
        }
        return array;
    }

    private LineSegment[] cheksize(int index) {
        int capacity = array_Line.length;
        if (index == capacity) {
            LineSegment[] copy = new LineSegment[2 * capacity];
            for (int j = 0; j < capacity; j++)
                copy[j] = array_Line[j];
            array_Line = copy;
        }
        return array_Line;
    }


    public int numberOfSegments() {
        // the number of line segments
        return line_number;
    }

    private Point[] remove_nullpointer(Point[] array, int index) {
        int n = array.length;
        Point[] copy = new Point[index];
        for (int i = 0; i < n; i++)
            if (array[i] != null)
                copy[i] = array[i];
        array = copy;
        return copy;
    }

    public LineSegment[] segments() {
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
        FastCollinearPoints collinear = new FastCollinearPoints(points);
        collinear.segments();
        for (LineSegment segment : collinear.segments()) {
            if (segment != null) {
                StdOut.println(segment);
                segment.draw();
            }
        }
        StdDraw.show();
    }


}

