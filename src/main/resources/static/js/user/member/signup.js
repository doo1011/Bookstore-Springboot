document.addEventListener('DOMContentLoaded', initEventListeners);

let isEmailValid = false;
let isUsernameValid = false;
let isPasswordValid = false;
let isPasswordConfirm = false;

function initEventListeners() {
    bindUsernameCheckButton();
    bindEmailSendButton();
    bindEmailCodeVerifyButton();
    bindPasswordValidate();
    bindPasswordConfirm();
    bindEmailValidate();
    checkRequired();
    bindUsernameInput();
}

function bindUsernameCheckButton() {
    const button = document.getElementById('btn-check-username');
    const input = document.getElementById('username');

    if (button && input) {
        button.addEventListener('click', function () {
            const username = input.value;
            fetch('/api/member/check-username', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/x-www-form-urlencoded'
                },
                body: `username=${encodeURIComponent(username)}`
            })
                .then(response => response.json())
                .then(data => {
                    if (data.success === true) {
                        isUsernameValid = true;
                        alert("사용 가능한 아이디입니다.");
                    } else {
                        alert("이미 사용 중인 아이디입니다.");
                    }
                })
                .catch(() => alert("아이디 확인 중 오류가 발생했습니다."));
        });
    }
}

function bindEmailSendButton() {
    const button = document.getElementById('btn-send-email');
    const input = document.querySelector('input[name="email"]');

    if (button && input) {
        button.addEventListener('click', function () {
            const email = input.value;
            emailCheck(email).then(data => {
                if (data) {
                    alert("이메일 인증 코드를 전송했습니다.");
                    fetch('/api/member/email/send-auth-code', {
                        method: 'POST',
                        headers: {
                            'Content-Type': 'application/x-www-form-urlencoded'
                        },
                        body: `email=${encodeURIComponent(email)}`
                    })
                        .catch(() => alert("이메일 인증 코드 전송 중 오류가 발생했습니다."));
                }
            })
        });
    }
}

function emailCheck(email) {
    return fetch('/api/member/check-email', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/x-www-form-urlencoded'
            },
            body: `email=${encodeURIComponent(email)}`
        })
            .then(response => response.json())
            .then(data => {
                if (data.success === false) {
                    alert("이미 사용 중인 이메일입니다.");
                    return false;
                } else {
                    return true;
                }
            })
            .catch(() => alert("이메일 중복 확인 중 오류가 발생했습니다."));
}

function bindEmailCodeVerifyButton() {
    const button = document.getElementById('btn-verify-email-code');
    const input = document.querySelector('input[name="emailCode"]');

    if (button && input) {
        button.addEventListener('click', function () {
            const code = input.value;

            fetch('/api/member/email/verify-code', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/x-www-form-urlencoded'
                },
                body: `code=${encodeURIComponent(code)}`
            })
                .then(response => response.json())
                .then(data => {
                    if (data.success === true) {
                        isEmailValid = true;
                        alert("인증되었습니다.");
                    } else {
                        alert("인증 번호가 일치하지 않습니다.")
                    }
                })
                .catch(() => alert("이메일 인증 번호 확인 중 오류가 발생했습니다."));
        });
    }
}

function bindUsernameInput() {
    const input = document.getElementById('username');

    input.addEventListener('input', function () {
        isUsernameValid = false;
    })
}

function bindPasswordValidate() {
    const passwordInput = document.getElementById('password');
    const passwordError = document.getElementById('password-error');

    passwordInput.addEventListener('input', function () {
        const password = passwordInput.value;

        if (validatePassword(password)) {
            isPasswordValid = true;
            passwordError.textContent = "사용 가능한 비밀번호입니다.";
            passwordError.style.color = "green";
            passwordError.hidden = false;
        } else {
            passwordError.textContent = "영문 대소문자, 숫자, 특수문자 포함 8자리 이상 입력하세요.";
            passwordError.style.color = "red";
            passwordError.hidden = false;
        }

        if (password.length === 0) {
            passwordError.hidden = true;
        }
    })
}

function bindPasswordConfirm() {
    const passwordInput = document.getElementById('password');
    const passwordConfirmInput = document.getElementById('password-confirm');
    const passwordConfirmError = document.getElementById('password-confirm-error');

    passwordConfirmInput.addEventListener('input', function () {
        const password = passwordInput.value;
        const passwordConfirm = passwordConfirmInput.value;

        if (password !== passwordConfirm) {
            passwordConfirmError.textContent = "비밀번호가 일치하지 않습니다.";
            passwordConfirmError.style.color = "red";
            passwordConfirmError.hidden = false;
        } else {
            isPasswordConfirm = true;
            passwordConfirmError.textContent = "비밀번호가 일치합니다.";
            passwordConfirmError.style.color = "green";
            passwordConfirmError.hidden = false;
        }

        if (password.length === 0) {
            passwordConfirmError.hidden = true;
        }
    })
}

function bindEmailValidate() {
    const emailInput = document.getElementById('email');
    const emailError = document.getElementById('email-error');

    emailInput.addEventListener('input', function () {
        const email = emailInput.value;

        if (!validateEmail(email)) {
            emailError.textContent = "올바른 이메일 형식이 아닙니다.";
            emailError.style.color = "red";
            emailError.hidden = false;
        } else {
            emailError.hidden = true;
        }

        if (email.length === 0) {
            emailError.hidden = true;
        }
    })
}

function checkRequired() {
    const form = document.getElementById('signup-form');

    form.addEventListener('submit', function (e) {
        const username = document.getElementById('username').value.trim();
        const password = document.getElementById('password').value.trim();
        const email = document.getElementById('email').value.trim();
        const name = document.getElementById('name').value.trim();
        const phone = document.getElementById('phone').value.trim();
        const termsAgree = document.getElementById('terms-agree-yn').checked;

        const missingFields = [];

        if (!username) missingFields.push("아이디");
        if (!password) missingFields.push("비밀번호");
        if (!email) missingFields.push("이메일");
        if (!name) missingFields.push("이름");
        if (!phone) missingFields.push("휴대폰 번호");
        if (!termsAgree) missingFields.push("약관 동의");
        if (!isEmailValid) missingFields.push("이메일 인증");
        if (!isUsernameValid) missingFields.push("아이디 중복 확인");
        if (!isPasswordValid) missingFields.push("비밀번호 유효성");
        if (!isPasswordConfirm) missingFields.push("비밀번호 확인")

        if (missingFields.length > 0) {
            e.preventDefault();
            alert("다음 항목을 입력하거나 선택해주세요:\n- " + missingFields.join("\n- "));
            return;
        }
    });
}

function validateEmail(email) {
    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    return emailRegex.test(email);
}

function validatePassword(password) {
    const passwordRegex = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[\W_]).{8,}$/;
    return passwordRegex.test(password);
}
