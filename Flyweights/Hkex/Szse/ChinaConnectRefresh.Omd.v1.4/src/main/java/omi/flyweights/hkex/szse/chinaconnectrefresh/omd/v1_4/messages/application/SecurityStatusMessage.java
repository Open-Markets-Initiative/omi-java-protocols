package omi.flyweights.hkex.szse.chinaconnectrefresh.omd.v1_4.messages.application;

import omi.flyweights.hkex.szse.chinaconnectrefresh.omd.v1_4.enums.SecurityTradingStatus;
import omi.flyweights.hkex.szse.chinaconnectrefresh.omd.v1_4.types.Codec;
import omi.flyweights.hkex.szse.chinaconnectrefresh.omd.v1_4.types.Flyweight;
import omi.flyweights.hkex.szse.chinaconnectrefresh.omd.v1_4.types.Message;
import omi.flyweights.hkex.szse.chinaconnectrefresh.omd.v1_4.types.TextView;

/**
 * Represents the SecurityStatusMessage message from the ChinaConnectRefresh protocol.
 *
 * <p>
 * The Security Status message is generated at the start of the business day if the security is halted, and whenever a security state or trading phase changes. Security Status messages for different markets (SSE and SZSE) are sent via different channels.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #securityCode()} starts, from the message's start.
     */
    public static final int SECURITY_CODE_OFFSET = 0;

    /**
     * Where {@link #securityTradingStatus()} starts, from the message's start.
     */
    public static final int SECURITY_TRADING_STATUS_OFFSET = 4;

    /**
     * Where {@link #tradingPhaseCode()} starts, from the message's start.
     */
    public static final int TRADING_PHASE_CODE_OFFSET = 8;

    private final TextView tradingPhaseCodeView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityStatusMessage() {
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
     * Uniquely identifies a security available for trading. 6 digit security codes with possible values 1 to 999999.
     *
     * @return the value
     */
    public long securityCode() {
        return Codec.getIntLE(buffer, offset + SECURITY_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifies the trading status of a security.
     *
     * @return the value, or null when the protocol declares none for {@link #securityTradingStatusRaw()}
     */
    public SecurityTradingStatus securityTradingStatus() {
        return SecurityTradingStatus.get(securityTradingStatusRaw());
    }

    /**
     * Identifies the trading status of a security.
     *
     * @return the value as it was sent
     */
    public short securityTradingStatusRaw() {
        return (short) (buffer.getByte(offset + SECURITY_TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Identifies the trading state of the security. Refer to TradingPhaseCode information in SSE and SZSE market data of this security for details.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingPhaseCode() {
        return tradingPhaseCodeView.wrap(buffer, offset + TRADING_PHASE_CODE_OFFSET);
    }

    /**
     * Identifies the trading state of the security. Refer to TradingPhaseCode information in SSE and SZSE market data of this security for details.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradingPhaseCodeRaw() {
        return Codec.getLongBE(buffer, offset + TRADING_PHASE_CODE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityCode=").append(securityCode());
        SecurityTradingStatus securityTradingStatus = securityTradingStatus();
        if (securityTradingStatus == null) {
            builder.append(", securityTradingStatus=").append(securityTradingStatusRaw());
        }
        else {
            builder.append(", securityTradingStatus=").append(securityTradingStatus.name());
        }
        builder.append(", tradingPhaseCode=").append(tradingPhaseCode());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
