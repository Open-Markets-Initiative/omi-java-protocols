package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.session;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.CommodityDerivIndicator;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.DirectElectronicAccess;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.LiquidityProvision;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.TradingCapacity;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Codec;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Flyweight;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Message;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.TextView;

/**
 * Represents the TraderLogonRequestMessage message from the Bgw protocol.
 *
 * <p>
 * TraderLogonRequestMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TraderLogonRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trader Logon Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 106;

    /**
     * Where {@link #originatorUserId()} starts, from the message's start.
     */
    public static final int ORIGINATOR_USER_ID_OFFSET = 0;

    /**
     * Where {@link #directElectronicAccess()} starts, from the message's start.
     */
    public static final int DIRECT_ELECTRONIC_ACCESS_OFFSET = 20;

    /**
     * Where {@link #tradingCapacity()} starts, from the message's start.
     */
    public static final int TRADING_CAPACITY_OFFSET = 21;

    /**
     * Where {@link #liquidityProvision()} starts, from the message's start.
     */
    public static final int LIQUIDITY_PROVISION_OFFSET = 22;

    /**
     * Where {@link #commodityDerivIndicator()} starts, from the message's start.
     */
    public static final int COMMODITY_DERIV_INDICATOR_OFFSET = 23;

    /**
     * Where {@link #investmentDecision()} starts, from the message's start.
     */
    public static final int INVESTMENT_DECISION_OFFSET = 24;

    /**
     * Where {@link #executionDecision()} starts, from the message's start.
     */
    public static final int EXECUTION_DECISION_OFFSET = 32;

    /**
     * Where {@link #clientIdCode()} starts, from the message's start.
     */
    public static final int CLIENT_ID_CODE_OFFSET = 40;

    /**
     * Where {@link #mifidId()} starts, from the message's start.
     */
    public static final int MIFID_ID_OFFSET = 48;

    /**
     * Where {@link #rawData()} starts, from the message's start.
     */
    public static final int RAW_DATA_OFFSET = 56;

    private final TextView originatorUserIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView rawDataView = new TextView(50, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TraderLogonRequestMessage() {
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
     * originatorUserID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView originatorUserId() {
        return originatorUserIdView.wrap(buffer, offset + ORIGINATOR_USER_ID_OFFSET);
    }

    /**
     * directElectronicAccess
     *
     * @return the value, or null when the protocol declares none for {@link #directElectronicAccessRaw()}
     */
    public DirectElectronicAccess directElectronicAccess() {
        return DirectElectronicAccess.get(directElectronicAccessRaw());
    }

    /**
     * directElectronicAccess
     *
     * @return the value as it was sent
     */
    public short directElectronicAccessRaw() {
        return (short) (buffer.getByte(offset + DIRECT_ELECTRONIC_ACCESS_OFFSET) & 0xFF);
    }

    /**
     * tradingCapacity
     *
     * @return the value, or null when the protocol declares none for {@link #tradingCapacityRaw()}
     */
    public TradingCapacity tradingCapacity() {
        return TradingCapacity.get(tradingCapacityRaw());
    }

    /**
     * tradingCapacity
     *
     * @return the value as it was sent
     */
    public short tradingCapacityRaw() {
        return (short) (buffer.getByte(offset + TRADING_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * liquidityProvision
     *
     * @return the value, or null when the protocol declares none for {@link #liquidityProvisionRaw()}
     */
    public LiquidityProvision liquidityProvision() {
        return LiquidityProvision.get(liquidityProvisionRaw());
    }

    /**
     * liquidityProvision
     *
     * @return the value as it was sent
     */
    public short liquidityProvisionRaw() {
        return (short) (buffer.getByte(offset + LIQUIDITY_PROVISION_OFFSET) & 0xFF);
    }

    /**
     * commodityDerivIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #commodityDerivIndicatorRaw()}
     */
    public CommodityDerivIndicator commodityDerivIndicator() {
        return CommodityDerivIndicator.get(commodityDerivIndicatorRaw());
    }

    /**
     * commodityDerivIndicator
     *
     * @return the value as it was sent
     */
    public short commodityDerivIndicatorRaw() {
        return (short) (buffer.getByte(offset + COMMODITY_DERIV_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * investmentDecision
     *
     * @return the value
     */
    public long investmentDecision() {
        return Codec.getLongLE(buffer, offset + INVESTMENT_DECISION_OFFSET);
    }

    /**
     * executionDecision
     *
     * @return the value
     */
    public long executionDecision() {
        return Codec.getLongLE(buffer, offset + EXECUTION_DECISION_OFFSET);
    }

    /**
     * clientIDCode
     *
     * @return the value
     */
    public long clientIdCode() {
        return Codec.getLongLE(buffer, offset + CLIENT_ID_CODE_OFFSET);
    }

    /**
     * mifidID
     *
     * @return the value
     */
    public long mifidId() {
        return Codec.getLongLE(buffer, offset + MIFID_ID_OFFSET);
    }

    /**
     * rawData
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rawData() {
        return rawDataView.wrap(buffer, offset + RAW_DATA_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("originatorUserId=").append(originatorUserId());
        DirectElectronicAccess directElectronicAccess = directElectronicAccess();
        if (directElectronicAccess == null) {
            builder.append(", directElectronicAccess=").append(directElectronicAccessRaw());
        }
        else {
            builder.append(", directElectronicAccess=").append(directElectronicAccess.name());
        }
        TradingCapacity tradingCapacity = tradingCapacity();
        if (tradingCapacity == null) {
            builder.append(", tradingCapacity=").append(tradingCapacityRaw());
        }
        else {
            builder.append(", tradingCapacity=").append(tradingCapacity.name());
        }
        LiquidityProvision liquidityProvision = liquidityProvision();
        if (liquidityProvision == null) {
            builder.append(", liquidityProvision=").append(liquidityProvisionRaw());
        }
        else {
            builder.append(", liquidityProvision=").append(liquidityProvision.name());
        }
        CommodityDerivIndicator commodityDerivIndicator = commodityDerivIndicator();
        if (commodityDerivIndicator == null) {
            builder.append(", commodityDerivIndicator=").append(commodityDerivIndicatorRaw());
        }
        else {
            builder.append(", commodityDerivIndicator=").append(commodityDerivIndicator.name());
        }
        builder.append(", investmentDecision=").append(investmentDecision());
        builder.append(", executionDecision=").append(executionDecision());
        builder.append(", clientIdCode=").append(clientIdCode());
        builder.append(", mifidId=").append(mifidId());
        builder.append(", rawData=").append(rawData());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
