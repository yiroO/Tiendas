import { z } from "zod";

export const LoginSchema = z.object({
    user: z.string({
        required_error: "El usuario es requerido"
    }),
    password: z.string({
        required_error: "La contraseña es requerida"
    }).min(10, 'La contraseña debe tener al menos 10 caracteres.')
});