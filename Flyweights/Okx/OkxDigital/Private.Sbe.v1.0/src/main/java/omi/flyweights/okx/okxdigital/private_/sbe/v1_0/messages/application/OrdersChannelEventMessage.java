package omi.flyweights.okx.okxdigital.private_.sbe.v1_0.messages.application;

import omi.flyweights.okx.okxdigital.private_.sbe.v1_0.enums.AmendResult;
import omi.flyweights.okx.okxdigital.private_.sbe.v1_0.enums.AmendSource;
import omi.flyweights.okx.okxdigital.private_.sbe.v1_0.enums.CancelSource;
import omi.flyweights.okx.okxdigital.private_.sbe.v1_0.enums.Category;
import omi.flyweights.okx.okxdigital.private_.sbe.v1_0.enums.ExecTypeOptional;
import omi.flyweights.okx.okxdigital.private_.sbe.v1_0.enums.RiskBypassResult;
import omi.flyweights.okx.okxdigital.private_.sbe.v1_0.enums.Side;
import omi.flyweights.okx.okxdigital.private_.sbe.v1_0.enums.State;
import omi.flyweights.okx.okxdigital.private_.sbe.v1_0.enums.TdMode;
import omi.flyweights.okx.okxdigital.private_.sbe.v1_0.types.Codec;
import omi.flyweights.okx.okxdigital.private_.sbe.v1_0.types.Flyweight;
import omi.flyweights.okx.okxdigital.private_.sbe.v1_0.types.Message;

/**
 * Represents the OrdersChannelEventMessage message from the Private protocol.
 *
 * <p>
 * OrdersChannelEventMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrdersChannelEventMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Orders Channel Event Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 140;

    /**
     * Where {@link #instIdCode()} starts, from the message's start.
     */
    public static final int INST_ID_CODE_OFFSET = 0;

    /**
     * Where {@link #ordId()} starts, from the message's start.
     */
    public static final int ORD_ID_OFFSET = 8;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 16;

    /**
     * Where {@link #tag()} starts, from the message's start.
     */
    public static final int TAG_OFFSET = 24;

    /**
     * Where {@link #pxMantissa()} starts, from the message's start.
     */
    public static final int PX_MANTISSA_OFFSET = 32;

    /**
     * Where {@link #pxExponent()} starts, from the message's start.
     */
    public static final int PX_EXPONENT_OFFSET = 40;

    /**
     * Where {@link #szMantissa()} starts, from the message's start.
     */
    public static final int SZ_MANTISSA_OFFSET = 41;

    /**
     * Where {@link #szExponent()} starts, from the message's start.
     */
    public static final int SZ_EXPONENT_OFFSET = 49;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 50;

    /**
     * Where {@link #tdMode()} starts, from the message's start.
     */
    public static final int TD_MODE_OFFSET = 51;

    /**
     * Where {@link #fillPxMantissaOptional()} starts, from the message's start.
     */
    public static final int FILL_PX_MANTISSA_OPTIONAL_OFFSET = 52;

    /**
     * Where {@link #fillSzMantissaOptional()} starts, from the message's start.
     */
    public static final int FILL_SZ_MANTISSA_OPTIONAL_OFFSET = 60;

    /**
     * Where {@link #fillTime()} starts, from the message's start.
     */
    public static final int FILL_TIME_OFFSET = 68;

    /**
     * Where {@link #tradeIdOptional()} starts, from the message's start.
     */
    public static final int TRADE_ID_OPTIONAL_OFFSET = 76;

    /**
     * Where {@link #execTypeOptional()} starts, from the message's start.
     */
    public static final int EXEC_TYPE_OPTIONAL_OFFSET = 84;

    /**
     * Where {@link #fillFeeMantissa()} starts, from the message's start.
     */
    public static final int FILL_FEE_MANTISSA_OFFSET = 85;

    /**
     * Where {@link #accFillSzMantissa()} starts, from the message's start.
     */
    public static final int ACC_FILL_SZ_MANTISSA_OFFSET = 93;

    /**
     * Where {@link #state()} starts, from the message's start.
     */
    public static final int STATE_OFFSET = 101;

    /**
     * Where {@link #feeMantissa()} starts, from the message's start.
     */
    public static final int FEE_MANTISSA_OFFSET = 102;

    /**
     * Where {@link #feeExponent()} starts, from the message's start.
     */
    public static final int FEE_EXPONENT_OFFSET = 110;

    /**
     * Where {@link #cancelSource()} starts, from the message's start.
     */
    public static final int CANCEL_SOURCE_OFFSET = 111;

    /**
     * Where {@link #amendSource()} starts, from the message's start.
     */
    public static final int AMEND_SOURCE_OFFSET = 112;

    /**
     * Where {@link #category()} starts, from the message's start.
     */
    public static final int CATEGORY_OFFSET = 113;

    /**
     * Where {@link #uTime()} starts, from the message's start.
     */
    public static final int U_TIME_OFFSET = 114;

    /**
     * Where {@link #cTime()} starts, from the message's start.
     */
    public static final int C_TIME_OFFSET = 122;

    /**
     * Where {@link #reqId()} starts, from the message's start.
     */
    public static final int REQ_ID_OFFSET = 130;

    /**
     * Where {@link #amendResult()} starts, from the message's start.
     */
    public static final int AMEND_RESULT_OFFSET = 138;

    /**
     * Where {@link #riskBypassResult()} starts, from the message's start.
     */
    public static final int RISK_BYPASS_RESULT_OFFSET = 139;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrdersChannelEventMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * instIdCode
     *
     * @return the value
     */
    public long instIdCode() {
        return Codec.getLongLE(buffer, offset + INST_ID_CODE_OFFSET);
    }

    /**
     * ordId
     *
     * @return the value
     */
    public long ordId() {
        return Codec.getLongLE(buffer, offset + ORD_ID_OFFSET);
    }

    /**
     * clOrdId
     *
     * @return the value
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * tag
     *
     * @return the value
     */
    public long tag() {
        return Codec.getLongLE(buffer, offset + TAG_OFFSET);
    }

    /**
     * pxMantissa
     *
     * @return the value
     */
    public long pxMantissa() {
        return Codec.getLongLE(buffer, offset + PX_MANTISSA_OFFSET);
    }

    /**
     * pxExponent
     *
     * @return the value
     */
    public byte pxExponent() {
        return buffer.getByte(offset + PX_EXPONENT_OFFSET);
    }

    /**
     * szMantissa
     *
     * @return the value
     */
    public long szMantissa() {
        return Codec.getLongLE(buffer, offset + SZ_MANTISSA_OFFSET);
    }

    /**
     * szExponent
     *
     * @return the value
     */
    public byte szExponent() {
        return buffer.getByte(offset + SZ_EXPONENT_OFFSET);
    }

    /**
     * side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * side
     *
     * @return the value as it was sent
     */
    public byte sideRaw() {
        return buffer.getByte(offset + SIDE_OFFSET);
    }

    /**
     * tdMode
     *
     * @return the value, or null when the protocol declares none for {@link #tdModeRaw()}
     */
    public TdMode tdMode() {
        return TdMode.get(tdModeRaw());
    }

    /**
     * tdMode
     *
     * @return the value as it was sent
     */
    public byte tdModeRaw() {
        return buffer.getByte(offset + TD_MODE_OFFSET);
    }

    /**
     * fillPxMantissa
     *
     * @return the value
     */
    public long fillPxMantissaOptional() {
        return Codec.getLongLE(buffer, offset + FILL_PX_MANTISSA_OPTIONAL_OFFSET);
    }

    /**
     * fillSzMantissa
     *
     * @return the value
     */
    public long fillSzMantissaOptional() {
        return Codec.getLongLE(buffer, offset + FILL_SZ_MANTISSA_OPTIONAL_OFFSET);
    }

    /**
     * fillTime
     *
     * @return the value
     */
    public long fillTime() {
        return Codec.getLongLE(buffer, offset + FILL_TIME_OFFSET);
    }

    /**
     * tradeId
     *
     * @return the value
     */
    public long tradeIdOptional() {
        return Codec.getLongLE(buffer, offset + TRADE_ID_OPTIONAL_OFFSET);
    }

    /**
     * execType
     *
     * @return the value, or null when the protocol declares none for {@link #execTypeOptionalRaw()}
     */
    public ExecTypeOptional execTypeOptional() {
        return ExecTypeOptional.get(execTypeOptionalRaw());
    }

    /**
     * execType
     *
     * @return the value as it was sent
     */
    public byte execTypeOptionalRaw() {
        return buffer.getByte(offset + EXEC_TYPE_OPTIONAL_OFFSET);
    }

    /**
     * fillFeeMantissa
     *
     * @return the value
     */
    public long fillFeeMantissa() {
        return Codec.getLongLE(buffer, offset + FILL_FEE_MANTISSA_OFFSET);
    }

    /**
     * accFillSzMantissa
     *
     * @return the value
     */
    public long accFillSzMantissa() {
        return Codec.getLongLE(buffer, offset + ACC_FILL_SZ_MANTISSA_OFFSET);
    }

    /**
     * state
     *
     * @return the value, or null when the protocol declares none for {@link #stateRaw()}
     */
    public State state() {
        return State.get(stateRaw());
    }

    /**
     * state
     *
     * @return the value as it was sent
     */
    public byte stateRaw() {
        return buffer.getByte(offset + STATE_OFFSET);
    }

    /**
     * feeMantissa
     *
     * @return the value
     */
    public long feeMantissa() {
        return Codec.getLongLE(buffer, offset + FEE_MANTISSA_OFFSET);
    }

    /**
     * feeExponent
     *
     * @return the value
     */
    public byte feeExponent() {
        return buffer.getByte(offset + FEE_EXPONENT_OFFSET);
    }

    /**
     * cancelSource
     *
     * @return the value, or null when the protocol declares none for {@link #cancelSourceRaw()}
     */
    public CancelSource cancelSource() {
        return CancelSource.get(cancelSourceRaw());
    }

    /**
     * cancelSource
     *
     * @return the value as it was sent
     */
    public byte cancelSourceRaw() {
        return buffer.getByte(offset + CANCEL_SOURCE_OFFSET);
    }

    /**
     * amendSource
     *
     * @return the value, or null when the protocol declares none for {@link #amendSourceRaw()}
     */
    public AmendSource amendSource() {
        return AmendSource.get(amendSourceRaw());
    }

    /**
     * amendSource
     *
     * @return the value as it was sent
     */
    public byte amendSourceRaw() {
        return buffer.getByte(offset + AMEND_SOURCE_OFFSET);
    }

    /**
     * category
     *
     * @return the value, or null when the protocol declares none for {@link #categoryRaw()}
     */
    public Category category() {
        return Category.get(categoryRaw());
    }

    /**
     * category
     *
     * @return the value as it was sent
     */
    public byte categoryRaw() {
        return buffer.getByte(offset + CATEGORY_OFFSET);
    }

    /**
     * uTime
     *
     * @return the value
     */
    public long uTime() {
        return Codec.getLongLE(buffer, offset + U_TIME_OFFSET);
    }

    /**
     * cTime
     *
     * @return the value
     */
    public long cTime() {
        return Codec.getLongLE(buffer, offset + C_TIME_OFFSET);
    }

    /**
     * reqId
     *
     * @return the value
     */
    public long reqId() {
        return Codec.getLongLE(buffer, offset + REQ_ID_OFFSET);
    }

    /**
     * amendResult
     *
     * @return the value, or null when the protocol declares none for {@link #amendResultRaw()}
     */
    public AmendResult amendResult() {
        return AmendResult.get(amendResultRaw());
    }

    /**
     * amendResult
     *
     * @return the value as it was sent
     */
    public byte amendResultRaw() {
        return buffer.getByte(offset + AMEND_RESULT_OFFSET);
    }

    /**
     * riskBypassResult
     *
     * @return the value, or null when the protocol declares none for {@link #riskBypassResultRaw()}
     */
    public RiskBypassResult riskBypassResult() {
        return RiskBypassResult.get(riskBypassResultRaw());
    }

    /**
     * riskBypassResult
     *
     * @return the value as it was sent
     */
    public byte riskBypassResultRaw() {
        return buffer.getByte(offset + RISK_BYPASS_RESULT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instIdCode=").append(instIdCode());
        builder.append(", ordId=").append(ordId());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", tag=").append(tag());
        builder.append(", pxMantissa=").append(pxMantissa());
        builder.append(", pxExponent=").append(pxExponent());
        builder.append(", szMantissa=").append(szMantissa());
        builder.append(", szExponent=").append(szExponent());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        TdMode tdMode = tdMode();
        if (tdMode == null) {
            builder.append(", tdMode=").append(tdModeRaw());
        }
        else {
            builder.append(", tdMode=").append(tdMode.name());
        }
        builder.append(", fillPxMantissaOptional=").append(fillPxMantissaOptional());
        builder.append(", fillSzMantissaOptional=").append(fillSzMantissaOptional());
        builder.append(", fillTime=").append(fillTime());
        builder.append(", tradeIdOptional=").append(tradeIdOptional());
        ExecTypeOptional execTypeOptional = execTypeOptional();
        if (execTypeOptional == null) {
            builder.append(", execTypeOptional=").append(execTypeOptionalRaw());
        }
        else {
            builder.append(", execTypeOptional=").append(execTypeOptional.name());
        }
        builder.append(", fillFeeMantissa=").append(fillFeeMantissa());
        builder.append(", accFillSzMantissa=").append(accFillSzMantissa());
        State state = state();
        if (state == null) {
            builder.append(", state=").append(stateRaw());
        }
        else {
            builder.append(", state=").append(state.name());
        }
        builder.append(", feeMantissa=").append(feeMantissa());
        builder.append(", feeExponent=").append(feeExponent());
        CancelSource cancelSource = cancelSource();
        if (cancelSource == null) {
            builder.append(", cancelSource=").append(cancelSourceRaw());
        }
        else {
            builder.append(", cancelSource=").append(cancelSource.name());
        }
        AmendSource amendSource = amendSource();
        if (amendSource == null) {
            builder.append(", amendSource=").append(amendSourceRaw());
        }
        else {
            builder.append(", amendSource=").append(amendSource.name());
        }
        Category category = category();
        if (category == null) {
            builder.append(", category=").append(categoryRaw());
        }
        else {
            builder.append(", category=").append(category.name());
        }
        builder.append(", uTime=").append(uTime());
        builder.append(", cTime=").append(cTime());
        builder.append(", reqId=").append(reqId());
        AmendResult amendResult = amendResult();
        if (amendResult == null) {
            builder.append(", amendResult=").append(amendResultRaw());
        }
        else {
            builder.append(", amendResult=").append(amendResult.name());
        }
        RiskBypassResult riskBypassResult = riskBypassResult();
        if (riskBypassResult == null) {
            builder.append(", riskBypassResult=").append(riskBypassResultRaw());
        }
        else {
            builder.append(", riskBypassResult=").append(riskBypassResult.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
