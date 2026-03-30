package com.gameengine.particles;

import com.gameengine.core.components.Transform;
import java.util.*;

class Particle {
    public float x, y;
    public float velocityX, velocityY;
    public float lifeTime;
    public float maxLifeTime;
    public float size;
    public int color;

    public Particle(float x, float y, float vx, float vy, float life, float size, int color) {
        this.x = x;
        this.y = y;
        this.velocityX = vx;
        this.velocityY = vy;
        this.lifeTime = life;
        this.maxLifeTime = life;
        this.size = size;
        this.color = color;
    }

    public void update(float deltaTime) {
        x += velocityX * deltaTime;
        y += velocityY * deltaTime;
        lifeTime -= deltaTime;
    }

    public boolean isAlive() {
        return lifeTime > 0;
    }

    public float getAlpha() {
        return lifeTime / maxLifeTime;
    }
}

public class ParticleEmitter {
    private List<Particle> particles;
    private float x, y;
    private float emissionRate;
    private int particleCount;

    public ParticleEmitter(float x, float y) {
        this.x = x;
        this.y = y;
        this.particles = new ArrayList<>();
        this.emissionRate = 10;
        this.particleCount = 0;
    }

    public void burst(int count) {
        for (int i = 0; i < count; i++) {
            float angle = (float)(Math.random() * Math.PI * 2);
            float speed = (float)(Math.random() * 200) + 100;
            float vx = (float)(Math.cos(angle) * speed);
            float vy = (float)(Math.sin(angle) * speed);

            Particle p = new Particle(x, y, vx, vy, 1.0f, 5, 0xFFFF00);
            particles.add(p);
        }
    }

    public void update(float deltaTime) {
        for (int i = particles.size() - 1; i >= 0; i--) {
            Particle p = particles.get(i);
            p.update(deltaTime);
            if (!p.isAlive()) {
                particles.remove(i);
            }
        }
    }

    public List<Particle> getParticles() { return particles; }
    public void setPosition(float x, float y) { this.x = x; this.y = y; }
    public int getParticleCount() { return particles.size(); }
}

