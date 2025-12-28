-- Tabla Persona (clase base)
CREATE TABLE persona (
    id SERIAL PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
    genero VARCHAR(50),
    edad INTEGER,
    identificacion VARCHAR(50) UNIQUE NOT NULL,
    direccion TEXT,
    telefono VARCHAR(20)
);

-- Tabla Cliente (hereda de Persona)
CREATE TABLE cliente (
    cliente_id SERIAL PRIMARY KEY,
    persona_id INTEGER NOT NULL UNIQUE,
    contrasena VARCHAR(255) NOT NULL,
    estado BOOLEAN DEFAULT TRUE,
    FOREIGN KEY (persona_id) REFERENCES persona(id) ON DELETE CASCADE
);

-- Tabla Cuenta
CREATE TABLE cuenta (
    id SERIAL PRIMARY KEY,
    numero_cuenta VARCHAR(50) UNIQUE NOT NULL,
    tipo_cuenta VARCHAR(50) NOT NULL,
    saldo_inicial DECIMAL(15,2) NOT NULL DEFAULT 0.00,
    estado BOOLEAN DEFAULT TRUE,
    cliente_id INTEGER NOT NULL UNIQUE,
    CONSTRAINT fk_cuenta_cliente
        FOREIGN KEY (cliente_id)
        REFERENCES cliente(cliente_id)
        ON DELETE CASCADE
);


-- Tabla Movimientos
CREATE TABLE movimiento (
    id SERIAL PRIMARY KEY,
    fecha TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    tipo_movimiento VARCHAR(50) NOT NULL,
    valor DECIMAL(15, 2) NOT NULL,
    saldo DECIMAL(15, 2) NOT NULL,
    cuenta_id INTEGER NOT NULL,
    FOREIGN KEY (cuenta_id) REFERENCES cuenta(id) ON DELETE CASCADE
);

-- Índices para mejorar el rendimiento
CREATE INDEX idx_cliente_persona ON cliente(persona_id);
CREATE INDEX idx_cuenta_cliente ON cuenta(cliente_id);
CREATE INDEX idx_cuenta_numero ON cuenta(numero_cuenta);
CREATE INDEX idx_movimiento_cuenta ON movimiento(cuenta_id);
CREATE INDEX idx_movimiento_fecha ON movimiento(fecha);

-- Comentarios para documentación
COMMENT ON TABLE persona IS 'Tabla base para datos personales';
COMMENT ON TABLE cliente IS 'Tabla de clientes que hereda de persona';
COMMENT ON TABLE cuenta IS 'Tabla de cuentas bancarias asociadas a clientes';
COMMENT ON TABLE movimiento IS 'Tabla de movimientos/transacciones de las cuentas';



CREATE TABLE persona_auditoria (
    audit_id SERIAL PRIMARY KEY,
    operacion VARCHAR(10) NOT NULL,
    audit_fecha TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    audit_usuario VARCHAR(100) NOT NULL DEFAULT current_user,

    id INTEGER,
    nombre VARCHAR(255),
    genero VARCHAR(50),
    edad INTEGER,
    identificacion VARCHAR(50),
    direccion TEXT,
    telefono VARCHAR(20)
);

CREATE OR REPLACE FUNCTION fn_persona_auditoria()
RETURNS TRIGGER
LANGUAGE plpgsql
AS $$
BEGIN
    INSERT INTO persona_auditoria (
        operacion,
        id,
        nombre,
        genero,
        edad,
        identificacion,
        direccion,
        telefono
    )
    VALUES (
        TG_OP,
        NEW.id,
        NEW.nombre,
        NEW.genero,
        NEW.edad,
        NEW.identificacion,
        NEW.direccion,
        NEW.telefono
    );

    RETURN NEW;
END;
$$;

CREATE TRIGGER trg_persona_auditoria
AFTER INSERT OR UPDATE
ON persona
FOR EACH ROW
EXECUTE FUNCTION fn_persona_auditoria();

CREATE TABLE cliente_auditoria (
    audit_id SERIAL PRIMARY KEY,
    operacion VARCHAR(10) NOT NULL,
    audit_fecha TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    audit_usuario VARCHAR(100) NOT NULL DEFAULT current_user,

    cliente_id INTEGER,
    persona_id INTEGER,
    contrasena VARCHAR(255),
    estado BOOLEAN
);

CREATE OR REPLACE FUNCTION fn_cliente_auditoria()
RETURNS TRIGGER
LANGUAGE plpgsql
AS $$
BEGIN
    INSERT INTO cliente_auditoria (
        operacion,
        cliente_id,
        persona_id,
        contrasena,
        estado
    )
    VALUES (
        TG_OP,
        NEW.cliente_id,
        NEW.persona_id,
        NEW.contrasena,
        NEW.estado
    );

    RETURN NEW;
END;
$$;

CREATE TRIGGER trg_cliente_auditoria
AFTER INSERT OR UPDATE
ON cliente
FOR EACH ROW
EXECUTE FUNCTION fn_cliente_auditoria();



CREATE TABLE cuenta_auditoria (
    audit_id SERIAL PRIMARY KEY,
    operacion VARCHAR(10) NOT NULL,
    audit_fecha TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    audit_usuario VARCHAR(100) NOT NULL DEFAULT current_user,

    id INTEGER,
    numero_cuenta VARCHAR(50),
    tipo_cuenta VARCHAR(50),
    saldo_inicial NUMERIC(15,2),
    estado BOOLEAN,
    cliente_id INTEGER
);

CREATE OR REPLACE FUNCTION fn_cuenta_auditoria()
RETURNS TRIGGER
LANGUAGE plpgsql
AS $$
BEGIN
    INSERT INTO cuenta_auditoria (
        operacion,
        id,
        numero_cuenta,
        tipo_cuenta,
        saldo_inicial,
        estado,
        cliente_id
    )
    VALUES (
        TG_OP,
        NEW.id,
        NEW.numero_cuenta,
        NEW.tipo_cuenta,
        NEW.saldo_inicial,
        NEW.estado,
        NEW.cliente_id
    );

    RETURN NEW;
END;
$$;


CREATE TRIGGER trg_cuenta_auditoria
AFTER INSERT OR UPDATE
ON cuenta
FOR EACH ROW
EXECUTE FUNCTION fn_cuenta_auditoria();


CREATE TABLE movimiento_auditoria (
    audit_id SERIAL PRIMARY KEY,
    operacion VARCHAR(10) NOT NULL,
    audit_fecha TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    audit_usuario VARCHAR(100) NOT NULL DEFAULT current_user,

    id INTEGER,
    fecha TIMESTAMP,
    tipo_movimiento VARCHAR(50),
    valor NUMERIC(15,2),
    saldo NUMERIC(15,2),
    cuenta_id INTEGER
);



CREATE OR REPLACE FUNCTION fn_movimiento_auditoria()
RETURNS TRIGGER
LANGUAGE plpgsql
AS $$
BEGIN
    INSERT INTO movimiento_auditoria (
        operacion,
        id,
        fecha,
        tipo_movimiento,
        valor,
        saldo,
        cuenta_id
    )
    VALUES (
        TG_OP,
        NEW.id,
        NEW.fecha,
        NEW.tipo_movimiento,
        NEW.valor,
        NEW.saldo,
        NEW.cuenta_id
    );

    RETURN NEW;
END;
$$;



CREATE TRIGGER trg_movimiento_auditoria
AFTER INSERT OR UPDATE
ON movimiento
FOR EACH ROW
EXECUTE FUNCTION fn_movimiento_auditoria();











