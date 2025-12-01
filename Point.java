import edu.princeton.cs.algs4.StdDraw;

import java.util.Comparator;

public class Point implements Comparable<Point> {

    private final int x;     // x-coordinate of this point
    private final int y;     // y-coordinate of this point

    /**
     * Initializes a new point.
     *
     * @param x the <em>x</em>-coordinate of the point
     * @param y the <em>y</em>-coordinate of the point
     */
    public Point(int x, int y) {
        /* DO NOT MODIFY */
        this.x = x;
        this.y = y;
    }

    /**
     * Draws this point to standard draw.
     */
    public void draw() {
        /* DO NOT MODIFY */
        StdDraw.point(x, y);
    }

    /**
     * Draws the line segment between this point and the specified point
     * to standard draw.
     *
     * @param that the other point
     */
    public void drawTo(Point that) {
        /* DO NOT MODIFY */
        StdDraw.line(this.x, this.y, that.x, that.y);
    }

    /**
     * Returns the slope between this point and the specified point.
     * Formally, if the two points are (x0, y0) and (x1, y1), then the slope
     * is (y1 - y0) / (x1 - x0). For completeness, the slope is defined to be
     * +0.0 if the line segment connecting the two points is horizontal;
     * Double.POSITIVE_INFINITY if the line segment is vertical;
     * and Double.NEGATIVE_INFINITY if (x0, y0) and (x1, y1) are equal.
     *
     * @param that the other point
     * @return the slope between this point and the specified point
     */
    public double slopeTo(Point that) {
        /* YOUR CODE HERE */
        double slop;
        if (that == null)
            throw new NullPointerException("the argument is null");
        if (that.x == this.x && that.y == this.y)
            return Double.NEGATIVE_INFINITY;
        else if (that.x == this.x && that.y != this.y)
            return Double.POSITIVE_INFINITY;
        else if (that.y == this.y && that.x != this.x)
            return 0.0;
        else
            slop = (double) (that.y - this.y) / (that.x - this.x);
        return slop;
    }

    /**
     * Compares two points by y-coordinate, breaking ties by x-coordinate.
     * Formally, the invoking point (x0, y0) is less than the argument point
     * (x1, y1) if and only if either y0 < y1 or if y0 = y1 and x0 < x1.
     *
     * @param that the other point
     * @return the value <tt>0</tt> if this point is equal to the argument
     * point (x0 = x1 and y0 = y1);
     * a negative integer if this point is less than the argument
     * point; and a positive integer if this point is greater than the
     * argument point
     */
    public int compareTo(Point that) {
        if (this.y == that.y && this.x == that.x)
            return 0;
        else if (this.y == that.y) {
            if (this.x < that.x)
                return -1;
            else
                return +1;
        }
        else if (this.y < that.y)
            return -1;
        else
            return +1;
    }

    /**
     * Compares two points by the slope they make with this point.
     * The slope is defined as in the slopeTo() method.
     *
     * @return the Comparator that defines this ordering on points
     */

    private class slop_order implements Comparator<Point> {
        private final Point referenc;

        slop_order(Point referenc) {
            this.referenc = referenc;
        }

        public int compare(Point v, Point w) {
            if (v == null || w == null)
                throw new NullPointerException("Arguments to compare() cannot be null");
            long distancv;
            long distancw;
            double slopeV = referenc.slopeTo(v);
            double slopeW = referenc.slopeTo(w);
            if (slopeV == slopeW)
                return 0;
            int slopeCompare = Double.compare(slopeV, slopeW);
            if (slopeCompare != 0)
                return slopeCompare;
            else {
                distancv = (v.x - referenc.x) * (v.x - referenc.x) + (v.y - referenc.y) * (v.y
                        - referenc.y);
                distancw = (w.x - referenc.x) * (w.x - referenc.x) + (w.y - referenc.y) * (w.y
                        - referenc.y);
                if (distancv == distancw)
                    return 0;
                else
                    return Long.compare(distancv, distancw);
            }
            /*if (slop1 == Double.POSITIVE_INFINITY && slop2 != Double.POSITIVE_INFINITY)
                return 1;
            else if (slop2 == Double.POSITIVE_INFINITY && slop1 != Double.POSITIVE_INFINITY)
                return -1;
            else if (slop1 == Double.NEGATIVE_INFINITY && slop2 == Double.NEGATIVE_INFINITY)
                return 0;
            else if (slop2 == Double.NEGATIVE_INFINITY && slop1 != Double.NEGATIVE_INFINITY)
                return 1;
            else if (slop1 == Double.NEGATIVE_INFINITY && slop2 != Double.NEGATIVE_INFINITY)
                return -1;
            else if (slop1 == Double.POSITIVE_INFINITY && slop2 == Double.POSITIVE_INFINITY)
                if (v.y == w.y)
                    if (v.x > w.x)
                        return 1;
                    else
                        return -1;
                else if (v.y > w.y)
                    return 1;
                else
                    return -1;
            else if (slop1 > slop2)
                return 1;
            else
                return -1; */

            // int slopeCompare = Double.compare(slop1, slop2);
            // if (slopeCompare != 0)
            // return slopeCompare;
            // int crossProduct = (v.x - referenc.x) * (w.y - referenc.y)
            //       - (v.y - referenc.y) * (w.x - referenc.x);
            // Double.compare(crossProduct,)
            // if (crossProduct < 0)
            //  return -1;
            // else if (crossProduct > 0)
            //    return 1;
            // else {
            // distancv = (v.y - referenc.y) * (v.y - referenc.y) + (v.x - referenc.x) * (v.x
            //        - referenc.x);
            // distancw = (w.y - referenc.y) * (w.y - referenc.y) + (w.x - referenc.x) * (w.x
            //        - referenc.x);
            // return Long.compare(distancv, distancw);
            // if (distancv < distancw)
            //    return -1;
            // else if (distancw < distancv)
            //    return 1;
            // else
            //    return 0;
        }


    }


    public Comparator<Point> slopeOrder() {
        /* YOUR CODE HERE */
        Comparator<Point> slopOrder = new slop_order(this);
        return slopOrder;
    }


    /**
     * Returns a string representation of this point.
     * This method is provide for debugging;
     * your program should not rely on the format of the string representation.
     *
     * @return a string representation of this point
     */
    public String toString() {
        /* DO NOT MODIFY */
        return "(" + x + ", " + y + ")";
    }

    /**
     * Unit tests the Point data type.
     */
    public static void main(String[] args) {
        /* YOUR CODE HERE */

        // Create some sample points
        Point p1 = new Point(0, 0);
        Point p2 = new Point(1, 1);
        Point p3 = new Point(2, 2);
        Point p4 = new Point(1, 0);
        Point p5 = new Point(0, 1);

        // Test slopeTo
        System.out.println("Slope between p1 and p2: " + p1.slopeTo(p2)); // Expected: 1.0
        System.out.println("Slope between p1 and p4: " + p1.slopeTo(p4)); // Expected: 0.0
        System.out.println("Slope between p1 and p5: " + p1.slopeTo(p5)); // Expected: Infinity

        // Test compareTo
        System.out.println("Compare p1 and p2: " + p1.compareTo(p2)); // Expected: -1 (p1 < p2)
        System.out.println("Compare p2 and p3: " + p2.compareTo(p3)); // Expected: -1 (p2 < p3)

        // Test slopeOrder
        Comparator<Point> comparator = p1.slopeOrder();
        System.out.println(
                "Comparator for p4 and p5 with respect to p1: " + comparator.compare(p4,
                                                                                     p5)); // Expected: < 0 (p4's slope < p5's slope)
        System.out.println(
                "Comparator for p2 and p3 with respect to p1: " + comparator.compare(p2,
                                                                                     p3)); // Expected: 0 (same slope)
    }

}



