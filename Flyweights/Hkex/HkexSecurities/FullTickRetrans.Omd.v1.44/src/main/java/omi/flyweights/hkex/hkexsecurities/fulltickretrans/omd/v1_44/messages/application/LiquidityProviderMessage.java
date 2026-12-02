package omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_44.messages.application;

import omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_44.groups.LiquidityProviderEntry;
import omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_44.groups.LiquidityProviderList;
import omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_44.types.Codec;
import omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_44.types.Flyweight;
import omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_44.types.Message;

/**
 * Represents the LiquidityProviderMessage message from the FullTickRetrans protocol.
 *
 * <p>
 * The Liquidity Provider message is generated at the start of the business day for securities that have at least one liquidity provider.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LiquidityProviderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Liquidity Provider Message";

    /**
     * The least length of the message in bytes, with no Liquidity Provider entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 6;

    /**
     * Where {@link #securityCode()} starts, from the message's start.
     */
    public static final int SECURITY_CODE_OFFSET = 0;

    /**
     * Where {@link #noLiquidityProviders()} starts, from the message's start.
     */
    public static final int NO_LIQUIDITY_PROVIDERS_OFFSET = 4;

    /**
     * Where {@link #liquidityProvider()} starts, from the message's start.
     */
    public static final int LIQUIDITY_PROVIDER_OFFSET = 6;

    private final LiquidityProviderList liquidityProviderList = new LiquidityProviderList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LiquidityProviderMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Liquidity Provider entries as {@link #noLiquidityProviders()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = LIQUIDITY_PROVIDER_OFFSET + (long) noLiquidityProviders() * LiquidityProviderEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Uniquely identifies a security available for trading. 5 digit security codes with possible values 1 to 99999.
     *
     * @return the value
     */
    public long securityCode() {
        return Codec.getIntLE(buffer, offset + SECURITY_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of liquidity providers within this message. 1 to 50.
     *
     * @return the value
     */
    public int noLiquidityProviders() {
        return Codec.getShortLE(buffer, offset + NO_LIQUIDITY_PROVIDERS_OFFSET) & 0xFFFF;
    }

    /**
     * Repeating group of liquidity providers.
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noLiquidityProviders()} counts
     */
    public LiquidityProviderList liquidityProvider() {
        return liquidityProviderList.wrap(buffer, offset + LIQUIDITY_PROVIDER_OFFSET, noLiquidityProviders());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityCode=").append(securityCode());
        builder.append(", noLiquidityProviders=").append(noLiquidityProviders());
        builder.append(", liquidityProvider=[");
        LiquidityProviderList entries = liquidityProvider();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
