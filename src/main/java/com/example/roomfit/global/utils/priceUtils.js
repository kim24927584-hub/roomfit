// 만원 단위 → 원 단위
export const toWon = (value) => {
    return Math.round(Number(value) * 10000);
};

// 원 단위 → 만원 단위
export const toManWon = (value) => {
    return Number(value) / 10000;
};

// 만원 단위 문자열 출력
export const formatManWon = (value) => {
    return `${toManWon(value).toLocaleString("ko-KR", {
        maximumFractionDigits: 4
    })}만원`;
};

// 원 단위 문자열 출력
export const formatWon = (value) => {
    return `${Number(value).toLocaleString("ko-KR")}원`;
};