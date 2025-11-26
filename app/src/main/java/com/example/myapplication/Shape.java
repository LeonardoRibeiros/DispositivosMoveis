package com.example.myapplication;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

public class Shape {
    public enum ShapeType {
        FREE_DRAW, RECTANGLE, CIRCLE
    }

    private final ShapeType type;
    private final int color;
    private final float startX, startY;
    private float endX, endY;
    private Path path; // Usado para FREE_DRAW

    // Construtor para Traço Livre (FREE_DRAW)
    public Shape(ShapeType type, int color, Path path) {
        this.type = type;
        this.color = color;
        this.startX = 0;
        this.startY = 0;
        this.path = path;
    }

    // Construtor para Retângulo e Círculo
    public Shape(ShapeType type, int color, float startX, float startY) {
        this.type = type;
        this.color = color;
        this.startX = startX;
        this.startY = startY;
        this.endX = startX;
        this.endY = startY;
    }

    public void setEndCoords(float endX, float endY) {
        this.endX = endX;
        this.endY = endY;
    }

    public void draw(Canvas canvas, Paint paint) {
        paint.setColor(color);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(10);

        switch (type) {
            case FREE_DRAW:
                canvas.drawPath(path, paint);
                break;
            case RECTANGLE:
                RectF rect = new RectF(Math.min(startX, endX), Math.min(startY, endY),
                        Math.max(startX, endX), Math.max(startY, endY));
                canvas.drawRect(rect, paint);
                break;
            case CIRCLE:
                float radius = (float) Math.sqrt(Math.pow(endX - startX, 2) + Math.pow(endY - startY, 2));
                canvas.drawCircle(startX, startY, radius, paint);
                break;
        }
    }
}