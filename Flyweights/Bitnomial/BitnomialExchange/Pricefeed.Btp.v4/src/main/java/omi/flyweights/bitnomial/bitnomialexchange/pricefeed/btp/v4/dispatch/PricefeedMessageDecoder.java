package omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.dispatch;

import omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.messages.application.BlockTrade;
import omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.messages.application.Level;
import omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.messages.application.ListProductsRequest;
import omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.messages.application.ProductListing;
import omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.messages.application.ProductListingEnd;
import omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.messages.application.Trade;
import omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Pricefeed Message selects by Pricefeed Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PricefeedMessageDecoder {

    private final ListProductsRequest listProductsRequest = new ListProductsRequest();

    private final ProductListing productListing = new ProductListing();

    private final ProductListingEnd productListingEnd = new ProductListingEnd();

    private final Trade trade = new Trade();

    private final Level level = new Level();

    private final BlockTrade blockTrade = new BlockTrade();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PricefeedMessageDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param pricefeedMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char pricefeedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (pricefeedMessageType) {
            case 'Q':
                listProductsRequest.wrap(buffer, offset, end);
                return listProductsRequest;
            case 'P':
                productListing.wrap(buffer, offset, end);
                return productListing;
            case 'E':
                productListingEnd.wrap(buffer, offset, end);
                return productListingEnd;
            case 'T':
                trade.wrap(buffer, offset, end);
                return trade;
            case 'L':
                level.wrap(buffer, offset, end);
                return level;
            case 'X':
                blockTrade.wrap(buffer, offset, end);
                return blockTrade;
            default:
                return null;
        }
    }
}
