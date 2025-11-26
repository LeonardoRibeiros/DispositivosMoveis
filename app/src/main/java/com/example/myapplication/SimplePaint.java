package com.example.myapplication;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

public class SimplePaint extends View {

    private Paint drawPaint;
    private List<Shape> drawnShapes; // "Camadas" de formas
    private Shape currentShape;

    private float currentX, currentY;
    private int currentColor = Color.BLACK;
    private Shape.ShapeType currentShapeType = Shape.ShapeType.FREE_DRAW;

    private Path drawPath;

    // --- CONSTRUTORES OBRIGATÓRIOS (CORREÇÃO DO ERRO) ---

    // Construtor principal para Views infladas via XML
    public SimplePaint(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        setupDrawing();
    }

    // Construtor com 3 argumentos (boa prática e compatibilidade)
    public SimplePaint(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        setupDrawing();
    }

    // ----------------------------------------------------

    private void setupDrawing() {
        drawnShapes = new ArrayList<>();
        drawPath = new Path();

        drawPaint = new Paint();
        drawPaint.setColor(currentColor);
        drawPaint.setAntiAlias(true);
        drawPaint.setStrokeWidth(10);
        drawPaint.setStyle(Paint.Style.STROKE);
        drawPaint.setStrokeJoin(Paint.Join.ROUND);
        drawPaint.setStrokeCap(Paint.Cap.ROUND);
    }

    public void setCurrentColor(int color) {
        this.currentColor = color;
    }

    public void setCurrentShapeType(Shape.ShapeType type) {
        this.currentShapeType = type;
    }

    public void clearCanvas() {
        drawnShapes.clear();
        invalidate();
    }

    public void undoLastShape() {
        if (!drawnShapes.isEmpty()) {
            drawnShapes.remove(drawnShapes.size() - 1);
            invalidate();
        }
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        // Desenha todas as formas no histórico ("Camadas")
        for (Shape s : drawnShapes) {
            s.draw(canvas, drawPaint);
        }

        // Desenha a forma atual em tempo real
        if (currentShape != null) {
            currentShape.draw(canvas, drawPaint);
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        float touchX = event.getX();
        float touchY = event.getY();

        switch (event.getAction()) {
            case MotionEvent.ACTION_DOWN:
                currentX = touchX;
                currentY = touchY;

                if (currentShapeType == Shape.ShapeType.FREE_DRAW) {
                    drawPath = new Path();
                    drawPath.moveTo(touchX, touchY);
                    currentShape = new Shape(currentShapeType, currentColor, drawPath);
                } else {
                    currentShape = new Shape(currentShapeType, currentColor, touchX, touchY);
                }
                break;

            case MotionEvent.ACTION_MOVE:
                if (currentShapeType == Shape.ShapeType.FREE_DRAW) {
                    drawPath.quadTo(currentX, currentY, (touchX + currentX) / 2, (touchY + currentY) / 2);
                    currentX = touchX;
                    currentY = touchY;
                } else {
                    currentShape.setEndCoords(touchX, touchY);
                }
                break;

            case MotionEvent.ACTION_UP:
                if (currentShape != null) {
                    if (currentShapeType != Shape.ShapeType.FREE_DRAW) {
                        currentShape.setEndCoords(touchX, touchY);
                    }
                    drawnShapes.add(currentShape);
                }
                currentShape = null;
                break;

            default:
                return false;
        }

        invalidate(); // Força o redesenho (chama onDraw())
        return true;
    }
}
