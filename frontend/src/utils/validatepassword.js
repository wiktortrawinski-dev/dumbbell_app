export const validatePassword = (pass) => {
    if (!pass) return { score: 0, requirements: {} };

    const requirements = {
        length: pass.length >= 8,
        hasUpper: /[A-Z]/.test(pass),
        hasNumber: /[0-9]/.test(pass),
        hasSpecial: /[!@#$%^&*(),.?":{}|<>]/.test(pass),
    };

    const score = Object.values(requirements).filter(Boolean).length;

    return { requirements, score };
};